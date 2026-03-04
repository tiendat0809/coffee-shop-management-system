package poly.cafe.util;

import java.awt.FlowLayout;
import java.awt.Image;
import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

/**
 * Hộp thoại chọn ảnh trong thư mục icons
 */
public class ImageChooserDialog extends JDialog {

    private String selectedIcon;

    public ImageChooserDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    private void initComponents() {
        setTitle("Chọn ảnh người dùng");
        setSize(500, 350);
        setLocationRelativeTo(getParent());

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // Tìm đường dẫn tới thư mục chứa icons
        File folder = getIconsFolder();

        if (folder != null && folder.exists()) {
            File[] files = folder.listFiles((dir, name)
                    -> name.toLowerCase().endsWith(".png")
                    || name.toLowerCase().endsWith(".jpg")
                    || name.toLowerCase().endsWith(".jpeg")
                    || name.toLowerCase().endsWith(".gif")
            );

            if (files != null && files.length > 0) {
                for (File f : files) {
                    String imgName = f.getName();
                    ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                    JButton btn = new JButton(new ImageIcon(
                            icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH)));
                    btn.setToolTipText(imgName);

                    btn.addActionListener(e -> {
                        selectedIcon = imgName;
                        dispose();
                    });

                    panel.add(btn);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy ảnh nào trong thư mục icons!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Không thể tìm thấy thư mục icons!");
        }

        JScrollPane scroll = new JScrollPane(panel);
        add(scroll);
    }

    /**
     * Xác định vị trí thư mục chứa icons (tương thích cả khi debug và khi chạy file .jar)
     */
    private File getIconsFolder() {
        try {
            
            File folder1 = new File("src/poly/cafe/icons");
            if (folder1.exists()) return folder1;

            File folder2 = new File("src/main/resources/poly/cafe/icons");
            if (folder2.exists()) return folder2;

            // Khi chạy trong JAR (dùng resource URL)
            URL url = getClass().getResource("/poly/cafe/icons");
            if (url != null) {
                return new File(url.toURI());
            }
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getSelectedIcon() {
        return selectedIcon;
    }
    
    
}
