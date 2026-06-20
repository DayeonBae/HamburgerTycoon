import javax.swing.*;
import java.awt.*;

// 게임 클리어 시 표시되는 엔딩 화면 프레임
public class EndingScreen extends JPanel {
    private FinalAssignment mainFrame;

    public EndingScreen(FinalAssignment mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(Color.BLACK); 

        // 엔딩 스토리
        String endingText = "<html><div style='text-align: center; font-family: 맑은 고딕;'>"
                + "힘겹게 백만 골드를 모아 현실세계로 돌아왔다...<br><br><br>"
                + "\"아... 꿈이었나...?\"<br><br><br><br>"
                + "<span style='font-size: 36px; color: gold;'>Game Clear&gt;</span>"
                + "</div></html>";

        JLabel textLabel = new JLabel(endingText, SwingConstants.CENTER);
        textLabel.setFont(new Font("맑은 고딕", Font.BOLD, 22));
        textLabel.setForeground(Color.WHITE); 

        add(textLabel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);
        
        JButton exitBtn = new JButton("게임 종료");
        exitBtn.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        exitBtn.setFocusPainted(false);
        exitBtn.setBackground(Color.DARK_GRAY);
        exitBtn.setForeground(Color.WHITE);
        
        exitBtn.addActionListener(e -> System.exit(0));
        
        bottomPanel.add(exitBtn);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 50, 0)); // 하단 여백
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
}