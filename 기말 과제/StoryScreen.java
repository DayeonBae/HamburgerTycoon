import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// 게임 시작 시 표시되는 스토리 화면 패널
public class StoryScreen extends JPanel {
    private FinalAssignment mainFrame;
    private int currentLine = 0; // 현재 표시 중인 스토리 라인 인덱스

    // 순서대로 표시할 스토리 텍스트
    private String[] storyLines = {
        "햄버거 집 알바만 10년 하다 이세계로 떨어진 당신...",
        "백만 골드를 모으면 원래 세계로 돌아갈 수 있다는 소문을 듣게 된다.",
        "마침 이 곳에는 '햄버거'라는 메뉴가 존재하지 않는다는 것을 알게 되어",
        "햄버거 장사를 해 이 위기를 헤쳐 나가기로 결심한다.",
        "과연 당신은 안전하게 집으로 돌아갈 수 있을까?"
    };

    private JLabel textLabel; // 스토리 텍스트 표시
    private JButton nextBtn; // 다음 줄로 넘김

    public StoryScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(Color.lightGray); 

        // 배경 이미지
        JLabel bgLabel = new JLabel();
    try {
        ImageIcon welcomeIcon = new ImageIcon("other/welcome.png");
        Image welcomeImg = welcomeIcon.getImage().getScaledInstance(600, 350, Image.SCALE_SMOOTH);
        bgLabel.setIcon(new ImageIcon(welcomeImg));
    } catch (Exception e) {
        bgLabel.setText("햄버거 타이쿤에 오신 것을 환영합니다.");
        bgLabel.setForeground(Color.LIGHT_GRAY);
        bgLabel.setFont(new Font("맑은 고딕", Font.BOLD, 30));
    }
    bgLabel.setHorizontalAlignment(SwingConstants.CENTER);
    add(bgLabel, BorderLayout.CENTER);

        // 하단 대화창 패널
        JPanel dialogPanel = new JPanel(new BorderLayout());
        dialogPanel.setPreferredSize(new Dimension(750, 150)); 
        dialogPanel.setBackground(Color.BLACK);
        dialogPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3)); 

        // 스토리 텍스트 레이블
        textLabel = new JLabel(storyLines[0], SwingConstants.CENTER);
        textLabel.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        textLabel.setForeground(Color.WHITE);
        dialogPanel.add(textLabel, BorderLayout.CENTER);

        // 다음 버튼
        nextBtn = new JButton("다음 ▶");
        nextBtn.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        nextBtn.setBackground(Color.BLACK);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.BLACK);
        btnPanel.add(nextBtn);
        dialogPanel.add(btnPanel, BorderLayout.SOUTH);

        add(dialogPanel, BorderLayout.SOUTH);

        // 버튼 클릭 또는 대화창 클릭 시 다음 줄로 이동
        nextBtn.addActionListener(e -> nextLine());
        dialogPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { nextLine(); }
        });
    }

    // 다음 스토리로 이동, 마지막 이후에는 메인 화면으로 전환
    private void nextLine() {
        currentLine++;
        if (currentLine < storyLines.length) {
            textLabel.setText(storyLines[currentLine]);
            if (currentLine == storyLines.length - 1) {
                nextBtn.setText("메인 화면으로 ▶");
            }
        } else {
            currentLine = 0; 
            textLabel.setText(storyLines[0]);
            nextBtn.setText("다음 ▶");
            mainFrame.showMainScreen(); 
        }
    }
}