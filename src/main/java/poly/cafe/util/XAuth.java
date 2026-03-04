/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.util;

import poly.cafe.entity.User;

/**
 *
 * @author Admin
 */
public class XAuth {

    public static User user = null; // ban đầu chưa đăng nhập

    // Kiểm tra đã đăng nhập chưa
    public static boolean isLogin() {
        return user != null;
    }

    // Kiểm tra user hiện tại có phải Manager không
    public static boolean isManager() {
        return isLogin() && user.isManager();
    }

    // Đăng xuất
    public static void clear() {
        user = null;
    }
}
