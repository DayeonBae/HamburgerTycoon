import javax.swing.*;
import java.awt.*;

// 메인 프레임
public class FinalAssignment extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContainer;
    
    // 플레이어 초반 골드 및 목표 골드
    public int gold = 50;
    public final int TARGET_GOLD = 1000000; 
    
    // 상점 업그레이드
    public double priceMultiplier = 1.0; 
    public double costMultiplier = 1.0;  
    public int ingredientUnlockLevel = 0; 
    public int partTimerLevel = 0; 
    public int partTimerBoostLevel = 0; 
    public int maxTime = 10;          
    public int timeLevel = 0;
    public double tipRate = 0.0;      
    public int interiorLevel = 0;
    public double discountRate = 0.0; 
    public int wholesaleLevel = 0;
    public int baseMargin = 20;       

    // 설정 옵션
    public boolean isMenuDescOn = false; 

    // 알바생 자동 수익 처리용 타이머 관련 필드
    private Timer idleTimer;
    private int idleSeconds = 0;
    private boolean isCleared = false; 
    
    // 각 화면 패널
    private StoryScreen storyScreen;
    private MainScreen mainScreen;
    private GameScreen gameScreen;
    private ShopScreen shopScreen;
    private EndingScreen endingScreen; 
    private SettingsScreen settingsScreen;
    private TutorialScreen tutorialScreen; 

    public FinalAssignment() {
        setTitle("햄버거 타이쿤");
        setSize(850, 700); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setResizable(false);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        // 각 화면 인스턴스 생성
        storyScreen = new StoryScreen(this);
        mainScreen = new MainScreen(this);
        gameScreen = new GameScreen(this);
        shopScreen = new ShopScreen(this);
        endingScreen = new EndingScreen(this); 
        settingsScreen = new SettingsScreen(this);
        tutorialScreen = new TutorialScreen(this); 

        // 카드 레이아웃에 각 화면 등록
        mainContainer.add(storyScreen, "Story");
        mainContainer.add(mainScreen, "Main");
        mainContainer.add(gameScreen, "Game");
        mainContainer.add(shopScreen, "Shop");
        mainContainer.add(endingScreen, "Ending"); 
        mainContainer.add(settingsScreen, "Settings");
        mainContainer.add(tutorialScreen, "Tutorial");
        add(mainContainer);
        
        // 1초마다 알바생 자동 수익 처리
        idleTimer = new Timer(1000, e -> processIdleIncome());
        idleTimer.start();

        showStoryScreen(); // 시작 시 스토리 화면 표시
    }

    // 알바생 자동 수익 처리 (1초마다)
    private void processIdleIncome() {
        if (partTimerLevel == 0 || isCleared) return; 
        
        idleSeconds++;
        int baseEarned = 0;
        
        // 알바생 고용 레벨 별 수익
        if (partTimerLevel >= 1) baseEarned += 10;                            // Lv.1 : 1초당 10G
        if (partTimerLevel >= 2 && idleSeconds % 5 == 0) baseEarned += 200;   // Lv.2 : 5초당 100G
        if (partTimerLevel >= 3 && idleSeconds % 2 == 0) baseEarned += 1000;  // Lv.3 : 2초당 1000G
        if (partTimerLevel >= 4) baseEarned += 20000;                         // Lv.4 : 1초당 20000G
        
        // 알바생 수익 증가 업그레이드
        if (baseEarned > 0) {
            double multiplier = 1.0;
            if (partTimerBoostLevel == 1) multiplier = 2.0;       // 200% 효율
            else if (partTimerBoostLevel == 2) multiplier = 3.0;  // 300% 효율
            else if (partTimerBoostLevel == 3) multiplier = 5.0;  // 500% 효율 
            else if (partTimerBoostLevel == 4) multiplier = 10.0; // 1000% 효율

            int finalEarned = (int)(baseEarned * multiplier);
            
            gold += finalEarned;
            mainScreen.updateScreenUI();
            shopScreen.updateScreenUI();
            checkGameClear(); 
        }
    }

    // 게임 클리어 조건 검사
    public void checkGameClear() {
        if (!isCleared && gold >= TARGET_GOLD) {
            isCleared = true;
            if (idleTimer != null) idleTimer.stop(); 
            showEndingScreen(); 
        }
    }

    // 숫자 천 단위 형식으로 변환
    public String formatNumber(int number) {
        return String.format("%,d", number);
    }

    // 각 화면 전환
    public void showStoryScreen() { 
        cardLayout.show(mainContainer, "Story"); 
    }
    
    public void showMainScreen() { 
        mainScreen.updateScreenUI(); 
        cardLayout.show(mainContainer, "Main"); 
    }
    
    public void showGameScreen() { 
        gameScreen.prepareGameUI(); 
        gameScreen.startGame();
        cardLayout.show(mainContainer, "Game"); 
    }
    
    public void showShopScreen() { 
        shopScreen.updateScreenUI(); 
        cardLayout.show(mainContainer, "Shop"); 
    }
    
    public void showEndingScreen() { 
        cardLayout.show(mainContainer, "Ending"); 
    } 
    
    public void showSettingsScreen() { 
        cardLayout.show(mainContainer, "Settings"); 
    }
    
    public void showTutorialScreen() { 
        cardLayout.show(mainContainer, "Tutorial"); 
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FinalAssignment().setVisible(true);
        });
    }
}