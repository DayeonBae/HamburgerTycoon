import javax.swing.*;
import java.awt.*;

// 메인 화면 패널
public class MainScreen extends JPanel {
    private FinalAssignment mainFrame;
    private JLabel goldLabel;

    public MainScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        // 상단 골드 표시
        goldLabel = new JLabel("", SwingConstants.CENTER);
        goldLabel.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        goldLabel.setBorder(BorderFactory.createEmptyBorder(40, 0, 10, 0));
        add(goldLabel, BorderLayout.NORTH);


        // 중앙 영역
        JPanel centerContainer = new JPanel();
        centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.X_AXIS));
        centerContainer.setOpaque(false);

        JPanel exampleBurgerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Ingredient[] example = {Ingredient.BUN, Ingredient.TOMATO, Ingredient.PATTY, Ingredient.LETTUCE, Ingredient.BUN};
                int panelW = getWidth();
                int panelH = getHeight();
                
                int imgW = (int)(panelW * 0.95); 
                int imgH = (int)(imgW * (50.0 / 120.0)); 
                int startY = panelH - imgH - 20; 
                int x = (panelW - imgW) / 2; 
                int yOffset = (int)(imgH * 0.2); 
                
                for(int i = 0; i < example.length; i++) {
                    Image img = example[i].getImage();
                    if(i == example.length - 1 && example[i] == Ingredient.BUN) img = example[i].getTopImage();
                    if(img != null) g2d.drawImage(img, x, startY, imgW, imgH, this);
                    startY -= yOffset; 
                }
            }
        };
        exampleBurgerPanel.setPreferredSize(new Dimension(400, 350));
        exampleBurgerPanel.setMaximumSize(new Dimension(400, 350));
        exampleBurgerPanel.setOpaque(false); 

        // 타이틀 이미지
        JPanel titlePanel = new JPanel() {
            Image titleImg;
            {
                try { ImageIcon titleIcon = new ImageIcon("other/title.png"); if (titleIcon.getIconWidth() > 0) titleImg = titleIcon.getImage(); } catch (Exception e) {}
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (titleImg != null) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    int panelW = getWidth();
                    int panelH = getHeight();
                    int imgW = panelW;
                    int imgH = (int)(imgW * (150.0 / 350.0));
                    if (imgH > panelH) { imgH = panelH; imgW = (int)(imgH * (350.0 / 150.0)); }
                    int x = (panelW - imgW) / 2;
                    int y = (panelH - imgH) / 2;
                    g2d.drawImage(titleImg, x, y, imgW, imgH, this);
                } else {
                    // 이미지 로드 실패 시 텍스트 대체
                    g.setFont(new Font("맑은 고딕", Font.BOLD, 36));
                    g.drawString("햄버거 타이쿤", 50, getHeight()/2);
                }
            }
        };
        titlePanel.setPreferredSize(new Dimension(500, 900));
        titlePanel.setMaximumSize(new Dimension(500, 900));
        titlePanel.setOpaque(false);
        
        centerContainer.add(Box.createHorizontalGlue());
        centerContainer.add(exampleBurgerPanel);
        centerContainer.add(Box.createRigidArea(new Dimension(10, 0))); 
        centerContainer.add(titlePanel);
        centerContainer.add(Box.createHorizontalGlue());
        add(centerContainer, BorderLayout.CENTER);

        // 하단 영역
        JPanel bottomContainer = new JPanel();
        bottomContainer.setLayout(new BoxLayout(bottomContainer, BoxLayout.Y_AXIS));
        bottomContainer.setOpaque(false);

        // 게임 시작, 상점 버튼
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        ImageButton startBtn = new ImageButton("button/gamestart_button.png", 180, 80);
        ImageButton shopBtn = new ImageButton("button/shop_button.png", 180, 80);
        startBtn.addActionListener(e -> mainFrame.showGameScreen());
        shopBtn.addActionListener(e -> mainFrame.showShopScreen());
        buttonPanel.add(startBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(10, 0))); 
        buttonPanel.add(shopBtn);
        
        JPanel settingsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        settingsPanel.setOpaque(false);

        ImageButton settingBtn = new ImageButton("button/settings_button.png", 120, 45); 
        settingBtn.setToolTipText("설정으로 이동");
        settingBtn.addActionListener(e -> mainFrame.showSettingsScreen()); 
        settingsPanel.add(settingBtn);

        bottomContainer.add(buttonPanel);
        bottomContainer.add(settingsPanel);
        add(bottomContainer, BorderLayout.SOUTH);
    }

    // 골드 표시 갱신 (현재 골드 / 목표 골드)
    public void updateScreenUI() {
        if (mainFrame != null) {
            String currentGold = mainFrame.formatNumber(mainFrame.gold);
            String targetGold = mainFrame.formatNumber(mainFrame.TARGET_GOLD);
            goldLabel.setText("<html>현재 보유 골드 : <font color='#FF7F00'>" + currentGold + "G</font> / 목표 : " + targetGold + "G</html>");
        }
    }
}