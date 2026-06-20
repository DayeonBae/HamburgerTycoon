import javax.swing.*;
import java.awt.*;

// 설정 화면 패널
public class SettingsScreen extends JPanel {
    private FinalAssignment mainFrame;
    private JButton menuDescBtn;
    private ImageButton viewTutorialBtn; 

    public SettingsScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE); 

        // 설정 타이틀 이미지
        JLabel titleLabel = new JLabel();
        try {
            ImageIcon titleIcon = new ImageIcon("other/settings_title.png");
            Image scaledImg = titleIcon.getImage().getScaledInstance(200, 120, Image.SCALE_SMOOTH);
            titleLabel.setIcon(new ImageIcon(scaledImg));
        } catch (Exception e) {
            titleLabel.setText("설정");
            titleLabel.setFont(new Font("맑은 고딕", Font.BOLD, 36));
        }

        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
    
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 150, 60, 150));
        centerPanel.setOpaque(false); 

        // 초보자용 메뉴 힌트 ON/OFF
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setOpaque(false); 
        JLabel menuLabel = new JLabel("초보자용 메뉴 힌트 표시");
        menuLabel.setFont(new Font("맑은 고딕", Font.BOLD, 20));
        
        ImageIcon onIcon = new ImageIcon(new ImageIcon("button/on_button.png").getImage().getScaledInstance(130, 60, Image.SCALE_SMOOTH));
        ImageIcon offIcon = new ImageIcon(new ImageIcon("button/off_button.png").getImage().getScaledInstance(130, 60, Image.SCALE_SMOOTH));

        menuDescBtn = new JButton(mainFrame.isMenuDescOn ? onIcon : offIcon);
        menuDescBtn.setPreferredSize(new Dimension(100, 45));
        menuDescBtn.setContentAreaFilled(false);
        menuDescBtn.setBorderPainted(false);
        menuDescBtn.setFocusPainted(false);
        menuDescBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        menuDescBtn.addActionListener(e -> {
            mainFrame.isMenuDescOn = !mainFrame.isMenuDescOn;
            menuDescBtn.setIcon(mainFrame.isMenuDescOn ? onIcon : offIcon);
        });
        
        menuPanel.add(menuLabel, BorderLayout.WEST);
        menuPanel.add(menuDescBtn, BorderLayout.EAST);

        // 튜토리얼 화면으로 이동
        JPanel viewTutPanel = new JPanel(new BorderLayout());
        viewTutPanel.setOpaque(false); 
        JLabel viewTutLabel = new JLabel("튜토리얼");
        viewTutLabel.setFont(new Font("맑은 고딕", Font.BOLD, 20));
        
        viewTutorialBtn = new ImageButton("button/see_button.png", 110, 60);
        viewTutorialBtn.setToolTipText("보기");
        viewTutorialBtn.addActionListener(e -> mainFrame.showTutorialScreen());
        
        viewTutPanel.add(viewTutLabel, BorderLayout.WEST);
        viewTutPanel.add(viewTutorialBtn, BorderLayout.EAST);

        centerPanel.add(menuPanel);
        centerPanel.add(viewTutPanel); 
        add(centerPanel, BorderLayout.CENTER);

        // 하단 메인 화면으로 돌아가기 버튼
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false); 
        ImageButton backBtn = new ImageButton("button/main_button.png", 150, 55);
        backBtn.setToolTipText("메인 화면으로");
        backBtn.addActionListener(e -> mainFrame.showMainScreen());
        bottomPanel.add(backBtn);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        add(bottomPanel, BorderLayout.SOUTH);
    }
}

// 튜토리얼 화면 패널
class TutorialScreen extends JPanel {
    private FinalAssignment mainFrame;

    public TutorialScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        
        // 튜토리얼 타이틀 이미지
        JLabel titleLabel = new JLabel();
        try {
            ImageIcon titleIcon = new ImageIcon("other/tutorial_title.png");
            Image scaledImg = titleIcon.getImage().getScaledInstance(250, 130, Image.SCALE_SMOOTH);
            titleLabel.setIcon(new ImageIcon(scaledImg));
        } catch (Exception e) {
            titleLabel.setText("튜토리얼");
            titleLabel.setFont(new Font("맑은 고딕", Font.BOLD, 32));
        }
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // 튜토리얼 내용 텍스트
        JTextArea tutorialArea = new JTextArea();
        tutorialArea.setFont(new Font("맑은 고딕", Font.PLAIN, 15));
        tutorialArea.setEditable(false); 
        tutorialArea.setMargin(new Insets(20, 30, 20, 30)); 
        tutorialArea.setBackground(Color.WHITE);
        tutorialArea.setOpaque(true);

        tutorialArea.setText(
                "1. 주문 확인\n"
                + "손님의 말풍선을 읽고 어떤 버거를 원하는지 파악하세요!\n"
                + "(※ 헷갈린다면 '설정' 화면에서 '초보자용 메뉴 힌트'를 ON으로 바꿔보세요!)\n\n"
                + "2. 버거 조립\n"
                + "아래의 재료 버튼을 눌러 주문대로 버거를 만드세요.\n"
                + "모든 햄버거는 반드시 '빵'으로 시작해서 '빵'으로 덮어야 완성됩니다!\n\n"
                + "3. 자동 서빙\n"
                + "마지막 '빵'을 덮고 1초만 기다리면 햄버거가 자동으로 손님에게 서빙됩니다.\n\n"
                + "4. 실수했을 땐?\n"
                + "재료를 잘못 쌓았거나 순서가 틀렸다면 당황하지 말고 '버리기' 버튼을 누르세요.\n"
                + "만약 재료를 잘못 쌓고 자동으로 서빙이 되어버린다면 완성도에 따라 돈을 적게 받게됩니다.\n\n"
                + "5. 상점 이용하기\n"
                + "장사로 번 돈은 메인 화면의 '상점'에서 사용하세요!\n"
                + "새로운 재료를 연구하거나, 가게를 업그레이드하고 알바생을 고용할 수 있습니다.\n\n\n"
                + "tip. 첫 장사 또는 재료 추가 시 '초보자 용 메뉴 힌트'를 키는 것을 추천드립니다."
        );

        JScrollPane scrollPane = new JScrollPane(tutorialArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 50, 20, 50));
        
        scrollPane.setOpaque(true);
        scrollPane.getViewport().setOpaque(true);
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false); 
        
        // 하단 설정 화면으로 돌아가기 버튼
        ImageButton backToSettingsBtn = new ImageButton("button/back_button.png", 150, 55);
        backToSettingsBtn.setToolTipText("돌아가기");
        backToSettingsBtn.addActionListener(e -> mainFrame.showSettingsScreen());
        bottomPanel.add(backToSettingsBtn);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        add(bottomPanel, BorderLayout.SOUTH);
    }
}