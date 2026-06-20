import javax.swing.ImageIcon;
import java.awt.Image;

public class ImageIngredient {

    // 재료 이미지 로드 (ingredient/ 폴더)
    public static Image loadImage(String path) {
        if (path == null || path.trim().isEmpty()) {
            return null; 
        }
        String fullPath = "ingredient/" + path; 
        try {
            ImageIcon icon = new ImageIcon(fullPath); 
            if (icon.getIconWidth() > 0) {
                return icon.getImage(); 
            }
        } catch (Exception e) {}
        return null; 
    }
    
    // 지정한 크기로 변경
    public static Image loadImage(String path, int width, int height) {
        if (path == null || path.trim().isEmpty()) return null; 
        try {
            ImageIcon icon = new ImageIcon(path); 
            if (icon.getIconWidth() > 0) {
                return icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            }
        } catch (Exception e) {}
        return null; // 로드 실패 시
    }
}