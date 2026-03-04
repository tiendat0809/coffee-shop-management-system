package poly.cafe.util;

import javax.swing.JOptionPane;

public class MsgBox {
    public static void alert(java.awt.Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message);
    }

    public static boolean confirm(java.awt.Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Xác nhận", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }

    public static String prompt(java.awt.Component parent, String message) {
        return JOptionPane.showInputDialog(parent, message);
    }
}
