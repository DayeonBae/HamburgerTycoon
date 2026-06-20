import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// 실제 햄버거 조리 및 송님 응대 게임 화면 패널
public class GameScreen extends JPanel {
    private FinalAssignment mainFrame;
    private int customerCount = 1; // 현재 손님 번호
    private final int MAX_CUSTOMERS = 10; // 한 번에 받을 수 있는 손님 수
    private int basePrice = 0; // 현재 주문의 기본 판매 가격

    private List<Ingredient> currentOrder = new ArrayList<>(); // 손님이 주문한 재료 목록
    private List<Ingredient> makingBurger = new ArrayList<>(); // 플레이어가 조리 중인 재료 목록
    private Random random = new Random();

    // UI 컴포넌트
    private JLabel topLabel, timerLabel;
    private JTextArea messageArea;
    private JPanel dynamicButtonPanel; 
    private JButton trashBtn, backBtn;

    private BurgerDrawPanel orderPanel;
    private BurgerDrawPanel makingPanel;

    private Timer timer;
    private Timer delayTimer; 
    private int timeLeft = 10;
    
    private List<Ingredient> availableIngredients = new ArrayList<>();

    public GameScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());

        // 상단 : 현재 골드 / 손님 수 표시 , 타이머 표시
        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topLabel = new JLabel("", SwingConstants.CENTER);
        topLabel.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        topLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        timerLabel = new JLabel("남은 시간 : ", SwingConstants.CENTER);
        timerLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        topPanel.add(topLabel);
        topPanel.add(timerLabel);
        add(topPanel, BorderLayout.NORTH);

        // 중앙 : 주문된 버거 / 조리 중 버거 , 하단 메시지
        JPanel centerPanel = new JPanel(new BorderLayout());
        JPanel graphicPanel = new JPanel(new GridLayout(1, 2, 10, 0)); 
        graphicPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        orderPanel = new BurgerDrawPanel("손님이 원하는 메뉴", true);
        makingPanel = new BurgerDrawPanel("만들고 있는 메뉴", false);
        graphicPanel.add(orderPanel);
        graphicPanel.add(makingPanel);
        centerPanel.add(graphicPanel, BorderLayout.CENTER);
        
        // 게임 진행 메시지 출력
        messageArea = new JTextArea(4, 20); 
        messageArea.setFont(new Font("맑은 고딕", Font.PLAIN, 14));
        messageArea.setEditable(false);
        centerPanel.add(new JScrollPane(messageArea), BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // 하단: 재료 버튼 패널, 버리기/메인 버튼
        JPanel bottomContainer = new JPanel(new BorderLayout());
        dynamicButtonPanel = new JPanel(new GridLayout(0, 6, 5, 5)); 
        dynamicButtonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        bottomContainer.add(dynamicButtonPanel, BorderLayout.CENTER);
        
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10)); 
        trashBtn = new ImageButton("button/trash_button.png", 120, 45);
        trashBtn.setToolTipText("버리기");

        backBtn = new ImageButton("button/main_button.png", 120, 45);
        backBtn.setToolTipText("메인으로 돌아가기");
        controlPanel.add(backBtn, BorderLayout.WEST);  
        controlPanel.add(trashBtn, BorderLayout.EAST); 
        bottomContainer.add(controlPanel, BorderLayout.SOUTH);
        bottomContainer.setPreferredSize(new Dimension(0, 160));
        add(bottomContainer, BorderLayout.SOUTH);

        // 손님 대기 시간 카운트 다운
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("남은 시간 : " + timeLeft + "초");
            if (timeLeft <= 0) {
                timer.stop();
                logMessage("시간 초과! 손님이 화를 내며 떠났습니다.");
                customerCount++;
                nextCustomer();
            }
        });


        // 버리기 버튼
        trashBtn.addActionListener(e -> {
            logMessage("만들던 햄버거를 버렸습니다.");
            makingBurger.clear();
            updateScreenUI();
        });
        
        // 메인으로 버튼
        backBtn.addActionListener(e -> {
            if (timer != null) timer.stop();
            if (delayTimer != null) delayTimer.stop(); 
            makingBurger.clear();
            currentOrder.clear();
            setGamePlayButtonsEnabled(true);
            mainFrame.showMainScreen();
        });
        // 0.5초마다 골드/파산 여부 체크, 갱신
        Timer uiRefreshTimer = new Timer(500, e -> {
            if (mainFrame.gold < 20) {
                mainFrame.gold += 50;
                logMessage("파산 위기입니다. 50골드를 지급합니다.");
            }
            if (this.isVisible()) {
                topLabel.setText("현재 골드 : " + mainFrame.formatNumber(mainFrame.gold) + "G  (손님: " + customerCount + "/" + MAX_CUSTOMERS + ")");
                topLabel.repaint();
            }
        });
        uiRefreshTimer.start(); 
    }

    // 게임 시작 전 해금된 재료에 따라 재료 버튼 생성
    public void prepareGameUI() {
        availableIngredients.clear();
        availableIngredients.add(Ingredient.PATTY);
        availableIngredients.add(Ingredient.TOMATO);
        availableIngredients.add(Ingredient.LETTUCE);
        if (mainFrame.ingredientUnlockLevel >= 1) { availableIngredients.add(Ingredient.CHEESE); availableIngredients.add(Ingredient.CHICKEN); }
        if (mainFrame.ingredientUnlockLevel >= 2) { availableIngredients.add(Ingredient.MUSHROOM); availableIngredients.add(Ingredient.ONION); }
        if (mainFrame.ingredientUnlockLevel >= 3) { availableIngredients.add(Ingredient.SHRIMP); availableIngredients.add(Ingredient.POTATO); availableIngredients.add(Ingredient.PORK_CUTLET); }

        dynamicButtonPanel.removeAll();

        ImageButton bunBtn = new ImageButton("button/bun_button.png", 100, 45);
        bunBtn.setToolTipText(Ingredient.BUN.getName() + " (" + calculateDiscountedCost(Ingredient.BUN) + "G)");
        if (bunBtn.getIcon() == null) bunBtn.setText("빵"); 
        bunBtn.addActionListener(e -> addIngredient(Ingredient.BUN)); 
        dynamicButtonPanel.add(bunBtn);

        for (Ingredient ing : availableIngredients) {
            String imgPath = "button/" + ing.name().toLowerCase() + "_button.png";
            ImageButton btn = new ImageButton(imgPath, 100, 45);
            
            btn.setToolTipText(ing.getName() + " (" + calculateDiscountedCost(ing) + "G)");
            
            if (btn.getIcon() == null) btn.setText(ing.getName());
            btn.addActionListener(e -> addIngredient(ing)); 
            dynamicButtonPanel.add(btn);
        }

        dynamicButtonPanel.revalidate();
        dynamicButtonPanel.repaint();
    }
    
    // 실제 재료 구매 비용 계산
    private int calculateDiscountedCost(Ingredient ing) {
        return (int)(ing.getCost() * mainFrame.costMultiplier * (1.0 - mainFrame.discountRate));
    }

    // 게임 시작
    public void startGame() {
        customerCount = 1;
        messageArea.setText("--- 장사를 시작합니다! ---\n");
        setGamePlayButtonsEnabled(true);
        nextCustomer();
    }

    // 다음 손님 처리
    private void nextCustomer() {
        if (customerCount > MAX_CUSTOMERS) {
            if (timer != null) timer.stop();
            timerLabel.setText("영업 종료");
            setGamePlayButtonsEnabled(false);
            JOptionPane.showMessageDialog(this, "오늘의 영업이 종료되었습니다!", "영업 종료", JOptionPane.INFORMATION_MESSAGE);
            mainFrame.showMainScreen();
            return;
        }
        setGamePlayButtonsEnabled(true); 
        makingBurger.clear();
        currentOrder.clear();
        
        // 주문 생성 "빵 - ... - 빵"
        currentOrder.add(Ingredient.BUN);
        List<Ingredient> options = new ArrayList<>(availableIngredients);
        Collections.shuffle(options, random);
        int innerCount = random.nextInt(Math.min(options.size(), 4)) + 1; 
        for (int i = 0; i < innerCount; i++) currentOrder.add(options.get(i));
        currentOrder.add(Ingredient.BUN);
        basePrice = (int)((currentOrder.stream().mapToInt(Ingredient::getCost).sum() + mainFrame.baseMargin) * mainFrame.priceMultiplier); 
        updateScreenUI();
        
        // 타이머 초기화 후 시작
        logMessage("\n[" + customerCount + "번째 손님] " + generateOrderText(currentOrder));
        if (timer != null) timer.stop();
        timeLeft = mainFrame.maxTime;
        timerLabel.setText("남은 시간 : " + timeLeft + "초");
        timer.start();
    }

    // 재료 버튼 클릭
    private void addIngredient(Ingredient ingredient) {
        int actualCost = calculateDiscountedCost(ingredient); 
        if (mainFrame.gold >= actualCost) {
            mainFrame.gold -= actualCost;
            makingBurger.add(ingredient);
            updateScreenUI();
            if (makingBurger.size() >= 2 && makingBurger.get(0) == Ingredient.BUN && makingBurger.get(makingBurger.size() - 1) == Ingredient.BUN) {
                if (timer != null) timer.stop(); 
                setGamePlayButtonsEnabled(false); 
                delayTimer = new Timer(1000, e -> submitBurger()); 
                delayTimer.setRepeats(false); 
                delayTimer.start();
            }
        } else {
            logMessage("골드가 부족합니다!");
        }
    }

    private void submitBurger() {
        evaluateBurger();
        customerCount++;
        nextCustomer();
    }

    // 버거 완성도 평가
    private void evaluateBurger() {
        int diff = Math.abs(currentOrder.size() - makingBurger.size());
        for (int i = 0; i < Math.min(currentOrder.size(), makingBurger.size()); i++) {
            if (currentOrder.get(i) != makingBurger.get(i)) diff++;
        }
        if (diff == 0) {
            int earned = basePrice + (int)(basePrice * mainFrame.tipRate);
            logMessage("완벽합니다! (+" + mainFrame.formatNumber(earned) + "G)");
            mainFrame.gold += earned;
            mainFrame.checkGameClear(); 
        } else if (diff == 1 || diff == 2) {
            int earned = (int) (basePrice * 0.8);
            logMessage("주문한 것과 다르지만 맛은 있네요. (+" + mainFrame.formatNumber(earned) + "G)");
            mainFrame.gold += earned;
            mainFrame.checkGameClear(); 
        } else {
            logMessage("주문과 다릅니다!");
        }
    }

    // 상단 골드/손님 표시 및 그래픽 갱신
    private void updateScreenUI() {
        topLabel.setText("현재 골드 : " + mainFrame.formatNumber(mainFrame.gold) + "G  (손님: " + customerCount + "/" + MAX_CUSTOMERS + ")");
        orderPanel.setOrder(currentOrder, generateOrderText(currentOrder));
        makingPanel.setIngredients(makingBurger);
    }

    // 메시지 로그 영역에 텍스트 추가
    private void logMessage(String msg) {
        messageArea.append(msg + "\n");
        messageArea.setCaretPosition(messageArea.getDocument().getLength());
    }

    // 재료 버튼 및 버리기 버튼 활성화 / 비활성화 토글
    private void setGamePlayButtonsEnabled(boolean enabled) {
        trashBtn.setEnabled(enabled);
        for(Component c : dynamicButtonPanel.getComponents()) c.setEnabled(enabled);
    }

    // 주문 재료 구성에 따라 손님 대사 생성
    private String generateOrderText(List<Ingredient> order) {
        boolean hasMeat = order.contains(Ingredient.PATTY) || order.contains(Ingredient.CHICKEN) || order.contains(Ingredient.PORK_CUTLET);
        if (!hasMeat && order.size() > 2 && !order.contains(Ingredient.SHRIMP)) return "야채 다이어트 버거 주세요!";
        else if (order.contains(Ingredient.CHEESE)) return "치즈 듬뿍 버거 주세요!";
        return "맛있는 햄버거 하나 주세요!";
    }

    // 내부 이미지 로드
    class BurgerDrawPanel extends JPanel {
        private String title;
        private List<Ingredient> ingredients = new ArrayList<>();
        private boolean isOrderPanel; 
        private Image customerImage; 
        private Image bubbleImage;   
        private String orderText = ""; 

        public BurgerDrawPanel(String title, boolean isOrderPanel) {
            this.title = title;
            this.isOrderPanel = isOrderPanel; 
            setBackground(Color.WHITE); 
            setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
            if (isOrderPanel) {
                try { 
                    ImageIcon cIcon = new ImageIcon("other/customer.png"); 
                    if (cIcon.getIconWidth() > 0) customerImage = cIcon.getImage(); 
                    
                    ImageIcon bIcon = new ImageIcon("other/bubble.png"); 
                    if (bIcon.getIconWidth() > 0) bubbleImage = bIcon.getImage(); 
                } catch (Exception e) {}
            }
        }
        
        public void setIngredients(List<Ingredient> ingredients) { this.ingredients = ingredients; repaint(); }
        public void setOrder(List<Ingredient> ingredients, String orderText) { this.ingredients = ingredients; this.orderText = orderText; repaint(); }

        private String getBurgerString(List<Ingredient> ingredients) {
            List<String> names = new ArrayList<>();
            for(Ingredient i : ingredients) names.add(i.getName());
            return String.join(" - ", names);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int panelW = getWidth(), panelH = getHeight();
            
            // 주문 패널에 손님 캐릭터 및 말풍선 넣기
            if (isOrderPanel) {
                int custW = (int)(panelW * 0.45); 
                int custH = (int)(custW * 1.1); 
                int custX = 10; 
                int custY = panelH - custH; 
                if (customerImage != null) g2d.drawImage(customerImage, custX, custY, custW, custH, this);
                
                int bubW = (int)(panelW * 0.6); 
                int bubH = (int)(bubW * 0.8); 
                int bubX = panelW - bubW - 10; 
                int bubY = 30; 
                if (bubbleImage != null) g2d.drawImage(bubbleImage, bubX, bubY, bubW, bubH, this);
            }
            
            // 패널 상단에 제목 텍스트 표시
            g2d.setFont(new Font("맑은 고딕", Font.BOLD, 15));
            g2d.setColor(Color.BLACK);
            g2d.drawString(title, (panelW - g2d.getFontMetrics().stringWidth(title)) / 2, 25);
            
            if (ingredients == null || ingredients.isEmpty()) return;
            
            // 버거 이미지 크기 및 위치
            int imgW = isOrderPanel ? (int)(panelW * 0.28) : (int)(panelW * 0.5);
            int imgH = (int)(imgW * (50.0 / 120.0));
            
            int x = isOrderPanel ? (int)(panelW * 0.15) + 170 : (panelW - imgW) / 2;
            int startY = isOrderPanel ? (int)(panelH * 0.6) - 75 : panelH - (int)(panelH * 0.1) - imgH;
            
            int yOffset = isOrderPanel ? (int)(imgH * 0.22) : (int)(imgH * 0.2); 
            
            // 재료를 아래부터 위로 쌓아서 그리기
            for (int i = 0; i < ingredients.size(); i++) {
                Ingredient ing = ingredients.get(i);
                Image imgToDraw = ing.getImage();
                
                // 마지막 빵은 위쪽 빵 이미지
                if (i == ingredients.size() - 1 && ing == Ingredient.BUN && ingredients.size() >= 2 && ing.getTopImage() != null) imgToDraw = ing.getTopImage();
                if (imgToDraw != null) g2d.drawImage(imgToDraw, x, startY, imgW, imgH, this);
                else { g2d.setColor(Color.GRAY); g2d.fillRoundRect(x, startY + (imgH/4), imgW, imgH/2, 15, 15); }
                startY -= yOffset; 
            }

            // 초보자용 메뉴 힌트가 on 상태 일 때 힌트 표시
            if (isOrderPanel && mainFrame.isMenuDescOn) {
                String descText = getBurgerString(ingredients);
                
                g2d.setFont(new Font("맑은 고딕", Font.BOLD, Math.max(10, panelW / 30)));
                FontMetrics fm = g2d.getFontMetrics();
                int textW = fm.stringWidth(descText);
                int textH = fm.getHeight();
                
                int paddingX = 8; 
                int paddingY = 4;  
                
                int rectW = textW + (paddingX * 2);
                int rectH = textH + (paddingY * 2);
                
                int rectX = panelW - rectW - 10;
                int rectY = panelH - rectH - 10; 
                
                g2d.setColor(new Color(220, 220, 220, 180)); 
                g2d.fillRoundRect(rectX, rectY, rectW, rectH, 10, 10); 
                
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRoundRect(rectX, rectY, rectW, rectH, 10, 10);
                
                g2d.setColor(Color.BLACK);
                g2d.drawString(descText, rectX + paddingX, rectY + paddingY + fm.getAscent());
            }
        }
    }
}