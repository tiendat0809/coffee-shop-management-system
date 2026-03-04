/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package poly.cafe.interfaces;

/**
 *
 * @author Admin
 */
public interface RevenueController {

    void open();            // hiển thị doanh thu mặc định (theo ngày)

    void selectTimeRange(); // hiển thị theo khoảng thời gian chọn

    void fillRevenue();     // hiển thị doanh thu
}
