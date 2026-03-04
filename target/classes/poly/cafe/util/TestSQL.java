/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class TestSQL {
    public static void main(String[] args) {
        try (Connection con = XJdbc.openConnection()) {
            System.out.println("✅ Kết nối SQL Server thành công!");
            
            // Test query
            String sql = "SELECT TOP 5 * FROM Categories";
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                
                while (rs.next()) {
                    System.out.println(rs.getString("Id") + " - " + rs.getString("Name"));
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Lỗi kết nối: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
}
