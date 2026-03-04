/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.entity;

import java.util.Date;
import lombok.*;

public class Revenue {

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByCategory {

        private String category;  // Tên loại
        private double revenue;   // Doanh thu
        private int quantity;     // Số lượng đồ uống đã bán
        private double minPrice;  // Giá bán thấp nhất
        private double maxPrice;  // Giá bán cao nhất
        private double avgPrice;  // Giá bán trung bình
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByUser {

        private String user;      // Tên đăng nhập nhân viên
        private double revenue;   // Doanh thu
        private int quantity;     // Số đơn hàng
        private Date firstTime;   // Đơn hàng đầu tiên
        private Date lastTime;    // Đơn hàng cuối cùng
    }
}
