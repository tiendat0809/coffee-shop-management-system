package poly.cafe.util;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class XImage {

    private static final int WIDTH = 120;
    private static final int HEIGHT = 120;
    private static final String ICON_DIR = "icons"; // thư mục nằm cạnh file .jar (runtime folder)

    // ✅ Lưu ảnh resize vào thư mục icons
    public static String saveResizedImage(File sourceFile, String outputName) throws IOException {
        BufferedImage original = ImageIO.read(sourceFile);
        Image scaled = original.getScaledInstance(WIDTH, HEIGHT, Image.SCALE_SMOOTH);

        BufferedImage buffered = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = buffered.createGraphics();
        g2d.drawImage(scaled, 0, 0, null);
        g2d.dispose();

        // Tạo thư mục icons nếu chưa tồn tại
        File dir = new File(ICON_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Ghi file vào thư mục
        File output = new File(dir, outputName);
        ImageIO.write(buffered, "png", output);

        return output.getName();
    }

    // ✅ Load icon: ưu tiên file ngoài, nếu không có thì lấy từ resources
    public static ImageIcon loadIcon(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return null;
        }

        File file = new File(ICON_DIR, fileName);
        if (file.exists()) {
            return new ImageIcon(file.getAbsolutePath());
        } else {
            java.net.URL url = XImage.class.getResource("/poly/cafe/icons/" + fileName);
            if (url != null) {
                return new ImageIcon(url);
            }
        }
        return null;
    }
}
