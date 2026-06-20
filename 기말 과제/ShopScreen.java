import javax.swing.*;
import java.awt.*;

// 상점 화면 패널
public class ShopScreen extends JPanel {
    private FinalAssignment mainFrame;
    private JLabel goldLabel; // 현재 보유 골드 표시
    
    // 각 업그레이드 항목의 설명
    private JLabel priceDesc = new JLabel();
    private JLabel ingDesc = new JLabel();
    private JLabel timeDesc = new JLabel();
    private JLabel intDesc = new JLabel();
    private JLabel ptDesc = new JLabel();
    private JLabel ptBoostDesc = new JLabel(); 

    // 각 업그레이드 항목 구매 버튼
    private JButton priceBtn = new JButton();
    private JButton ingBtn = new JButton();
    private JButton timeBtn = new JButton();
    private JButton intBtn = new JButton();
    private JButton ptBtn = new JButton();
    private JButton ptBoostBtn = new JButton(); 

    private int priceLevel = 0;

    // 각 업그레이드 단계별 비용
    private final int[] PRICE_COSTS = {500, 3000, 15000, 25000, 40000};
    private final int[] ING_COSTS = {2000, 5000, 10000};
    private final int[] TIME_COSTS = {5000, 10000};
    private final int[] INT_COSTS = {1000, 7000, 50000};
    private final int[] PT_COSTS = {2000, 10000, 50000, 100000};
    private final int[] PT_BOOST_COSTS = {10000, 30000, 70000}; 

    public ShopScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        // 상단 : 상점 타이틀 + 현재 골드
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel titleLabel = new JLabel();
        try {
            ImageIcon titleIcon = new ImageIcon("other/shop_title.png");
            Image scaledImg = titleIcon.getImage().getScaledInstance(200, 120, Image.SCALE_SMOOTH);
            titleLabel.setIcon(new ImageIcon(scaledImg));
        } catch (Exception e) {
            titleLabel.setText("상점");
            titleLabel.setFont(new Font("맑은 고딕", Font.BOLD, 36));
        }
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
    
        goldLabel = new JLabel("", SwingConstants.CENTER);
        goldLabel.setFont(new Font("맑은 고딕", Font.BOLD, 20));
        goldLabel.setForeground(new Color(255, 127, 0)); 
    
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(goldLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // 중앙 : 업그레이드 항목 목록 (스크롤)
        JPanel listPanel = new JPanel(new GridLayout(0, 1, 10, 15));
        listPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        listPanel.add(createPanel("단가 상승 연구", priceDesc, priceBtn));
        listPanel.add(createPanel("신규 재료 해금", ingDesc, ingBtn));
        listPanel.add(createPanel("영업 시간 연장", timeDesc, timeBtn));
        listPanel.add(createPanel("가게 인테리어", intDesc, intBtn));
        listPanel.add(createPanel("알바생 고용", ptDesc, ptBtn));
        listPanel.add(createPanel("알바생 수익 증가", ptBoostDesc, ptBoostBtn)); 

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(listPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(wrapper);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); 
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // 하단 : 메인 화면으로 돌아가기 버튼
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false); 
        
        ImageButton backBtn = new ImageButton("button/main_button.png", 150, 55);
        backBtn.setToolTipText("메인 화면으로 돌아가기");
        backBtn.addActionListener(e -> mainFrame.showMainScreen());
        
        bottomPanel.add(backBtn);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        add(bottomPanel, BorderLayout.SOUTH);

        // 각 업그레이드 버튼에 이벤트 연결
        priceBtn.addActionListener(e -> upgradePrice());
        ingBtn.addActionListener(e -> upgradeIngredient());
        timeBtn.addActionListener(e -> upgradeTime());
        intBtn.addActionListener(e -> upgradeInterior());
        ptBtn.addActionListener(e -> upgradePartTime());
        ptBoostBtn.addActionListener(e -> upgradePartTimeBoost()); 

        updateScreenUI();
    }

    // 업그레이드 항목 패널 생성
    private JPanel createPanel(String title, JLabel desc, JButton btn) {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), title, 
                javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, 
                new Font("맑은 고딕", Font.BOLD, 15)));
        
        desc.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        desc.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        btn.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(110, 40)); 
        
        p.add(desc, BorderLayout.CENTER);
        p.add(btn, BorderLayout.EAST);
        return p;
    }

    // 단가 상승 연구 업그레이드
    private void upgradePrice() {
        if (priceLevel >= PRICE_COSTS.length) return;
        int cost = PRICE_COSTS[priceLevel];
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.priceMultiplier *= 2.0; 
            priceLevel++;
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 신규 재료 해금 업그레이드
    private void upgradeIngredient() {
        if (mainFrame.ingredientUnlockLevel >= ING_COSTS.length) return;
        int cost = ING_COSTS[mainFrame.ingredientUnlockLevel]; 
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.ingredientUnlockLevel++;
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 영업 시간 연장 업그레이드
    private void upgradeTime() {
        if (mainFrame.timeLevel >= TIME_COSTS.length) return;
        int cost = TIME_COSTS[mainFrame.timeLevel];
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.maxTime += 2;
            mainFrame.timeLevel++;
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 가게 인테리어 업그레이드 (팁 증가)
    private void upgradeInterior() {
        if (mainFrame.interiorLevel >= INT_COSTS.length) return;
        int cost = INT_COSTS[mainFrame.interiorLevel];
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.interiorLevel++;
            if (mainFrame.interiorLevel == 1){
                mainFrame.tipRate = 0.1;
            } else if (mainFrame.interiorLevel == 2){
                mainFrame.tipRate = 0.5;
            } else if (mainFrame.interiorLevel == 3){
                mainFrame.tipRate = 1.0;
            }
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 알바생 고용 업그레이드
    private void upgradePartTime() {
        if (mainFrame.partTimerLevel >= PT_COSTS.length) return;
        int cost = PT_COSTS[mainFrame.partTimerLevel]; 
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.partTimerLevel++;
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 알바생 수익 증가 업그레이드
    private void upgradePartTimeBoost() {
        if (mainFrame.partTimerBoostLevel >= PT_BOOST_COSTS.length) return;
        int cost = PT_BOOST_COSTS[mainFrame.partTimerBoostLevel];
        if (mainFrame.gold >= cost) {
            mainFrame.gold -= cost;
            mainFrame.partTimerBoostLevel++;
            updateScreenUI();
        } else { showNoMoney(); }
    }

    // 골드 부족 경고
    private void showNoMoney() {
        JOptionPane.showMessageDialog(this, "골드가 부족합니다!", "알림", JOptionPane.WARNING_MESSAGE);
    }

    // 화면 UI 전체 갱신, 업그레이드 설명
    public void updateScreenUI() {
        if (mainFrame == null) return;
        goldLabel.setText("현재 보유 골드 : " + mainFrame.formatNumber(mainFrame.gold) + "G");

        priceDesc.setText("<html>버거 단가를 현재 가격의 2배(200%)로 상승시킵니다. (현재 배율: " + (int)(mainFrame.priceMultiplier * 100) + "%)<br>"
                + "레벨: " + priceLevel + " / " + PRICE_COSTS.length + "</html>");
        if (priceLevel >= PRICE_COSTS.length) { priceBtn.setText("MAX"); priceBtn.setEnabled(false); }
        else { priceBtn.setText(mainFrame.formatNumber(PRICE_COSTS[priceLevel]) + "G"); priceBtn.setEnabled(true); }

        ingDesc.setText("<html>더 비싼 햄버거를 만들 수 있는 신규 재료를 해금합니다.<br>레벨: " + mainFrame.ingredientUnlockLevel + " / " + ING_COSTS.length + "</html>");
        if (mainFrame.ingredientUnlockLevel >= ING_COSTS.length) { ingBtn.setText("MAX"); ingBtn.setEnabled(false); }
        else { ingBtn.setText(mainFrame.formatNumber(ING_COSTS[mainFrame.ingredientUnlockLevel]) + "G"); ingBtn.setEnabled(true); }

        timeDesc.setText("<html>손님이 기다려주는 시간이 2초 늘어납니다. (현재: " + mainFrame.maxTime + "초)<br>레벨: " + mainFrame.timeLevel + " / " + TIME_COSTS.length + "</html>");
        if (mainFrame.timeLevel >= TIME_COSTS.length) { timeBtn.setText("MAX"); timeBtn.setEnabled(false); }
        else { timeBtn.setText(mainFrame.formatNumber(TIME_COSTS[mainFrame.timeLevel]) + "G"); timeBtn.setEnabled(true); }

        String nextTip = "MAX";
        if (mainFrame.interiorLevel == 0) nextTip = "10%";
        else if (mainFrame.interiorLevel == 1) nextTip = "50%";
        else if (mainFrame.interiorLevel == 2) nextTip = "100%";

        intDesc.setText("<html>손님들이 버거에 감동하여 추가 팁을 줍니다.<br>"
                + "다음 강화 팁: " + nextTip + " (현재 적용 팁: " + (int)(mainFrame.tipRate * 100) + "%)<br>"
                + "레벨: " + mainFrame.interiorLevel + " / " + INT_COSTS.length + "</html>");
        if (mainFrame.interiorLevel >= INT_COSTS.length) { intBtn.setText("MAX"); intBtn.setEnabled(false); }
        else { intBtn.setText(mainFrame.formatNumber(INT_COSTS[mainFrame.interiorLevel]) + "G"); intBtn.setEnabled(true); }

        String ptText = "<html>대기 상태에서도 자동으로 수익을 얻습니다. (효과 중첩 적용)<br>";
        if (mainFrame.partTimerLevel == 0) {
            ptText += "다음 레벨(Lv.1) 효과: 1초당 10G 자동 획득<br>";
        } else if (mainFrame.partTimerLevel == 1) {
            ptText += "현재 상태: 1초당 10G 획득 중<br>다음 레벨(Lv.2) 효과: 5초당 200G 추가 누적<br>";
        } else if (mainFrame.partTimerLevel == 2) {
            ptText += "현재 상태: 1초당 10G + 5초당 200G 획득 중<br>다음 레벨(Lv.3) 효과: 2초당 1,000G 추가 누적<br>";
        } else if (mainFrame.partTimerLevel == 3) {
            ptText += "현재 상태: 1초당 10G + 5초당 200G + 2초당 1,000G 획득 중<br>다음 레벨(Lv.4) 효과: 1초당 20,000G 추가 누적<br>";
        } else {
            ptText += "현재 상태: 모든 전설의 알바생들이 풀가동 중입니다!<br>";
        }
        ptText += "현재 레벨: " + mainFrame.partTimerLevel + " / " + PT_COSTS.length + "</html>";
        ptDesc.setText(ptText);

        if (mainFrame.partTimerLevel >= PT_COSTS.length) { ptBtn.setText("MAX"); ptBtn.setEnabled(false); }
        else { ptBtn.setText(mainFrame.formatNumber(PT_COSTS[mainFrame.partTimerLevel]) + "G"); ptBtn.setEnabled(true); }

        String currentBoost = "100%";
        if (mainFrame.partTimerBoostLevel == 1) currentBoost = "200%";
        else if (mainFrame.partTimerBoostLevel == 2) currentBoost = "300%";
        else if (mainFrame.partTimerBoostLevel == 3) currentBoost = "500%";
        else if (mainFrame.partTimerBoostLevel == 4) currentBoost = "1000%";
        
        String nextBoost = "MAX";
        if (mainFrame.partTimerBoostLevel == 0) nextBoost = "200%";
        else if (mainFrame.partTimerBoostLevel == 1) nextBoost = "300%";
        else if (mainFrame.partTimerBoostLevel == 2) nextBoost = "500%";
        else if (mainFrame.partTimerBoostLevel == 3) nextBoost = "1000%";
        
        ptBoostDesc.setText("<html>알바생들이 벌어오는 모든 수익금을 배율 강화합니다.<br>"
                + "다음 강화 효율: " + nextBoost + " 상승 (현재 배율 효율: " + currentBoost + ")<br>"
                + "현재 레벨: " + mainFrame.partTimerBoostLevel + " / " + PT_BOOST_COSTS.length + "</html>");
        if (mainFrame.partTimerBoostLevel >= PT_BOOST_COSTS.length) { ptBoostBtn.setText("MAX"); ptBoostBtn.setEnabled(false); }
        else { ptBoostBtn.setText(mainFrame.formatNumber(PT_BOOST_COSTS[mainFrame.partTimerBoostLevel]) + "G"); ptBoostBtn.setEnabled(true); }
    }
}