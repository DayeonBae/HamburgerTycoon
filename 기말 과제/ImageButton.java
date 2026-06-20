import javax.swing.*;
import java.awt.*;

// 이미지를 아이콘으로 사용
public class ImageButton extends JButton {

    // imagePath : 버튼 이미지 경로, width/height : 버튼 크기
    public ImageButton(String imagePath, int width, int height) {
        try {
            ImageIcon icon = new ImageIcon(imagePath);
            
            if (icon.getIconWidth() > 0) {
                // 기본 상태 이미지 설정
                Image normalImg = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                setIcon(new ImageIcon(normalImg));
                
                // 클릭 상태 이미지 (기본 크기의 90%로 축소)
                int pressedWidth = (int)(width * 0.9);
                int pressedHeight = (int)(height * 0.9);
                Image pressedImg = icon.getImage().getScaledInstance(pressedWidth, pressedHeight, Image.SCALE_SMOOTH);
                setPressedIcon(new ImageIcon(pressedImg));
                
            } else {
                System.out.println("❌ 버튼 이미지 로드 실패: " + imagePath);
                setText("이미지 없음"); 
            }
        } catch (Exception e) {
            System.out.println("❌ 버튼 이미지 경로 에러: " + imagePath);
        }

        // 버튼 기본 스타일 제거 (이미지만 표시)
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        
        setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        
        setPreferredSize(new Dimension(width, height));
    }
}