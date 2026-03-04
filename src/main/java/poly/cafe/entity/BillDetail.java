package poly.cafe.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Thực thể chi tiết hóa đơn (Bill Detail) — Liên kết giữa Bill và Drink
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class BillDetail {

    private Long id;           // Khóa chính (ID dòng chi tiết)
    private Long billId;       // 🔹 Sửa từ int -> Long để khớp kiểu DB (BIGINT)
    private String drinkId;    // Mã đồ uống
    private double unitPrice;  // Đơn giá
    private double discount;   // Giảm giá (ví dụ: 0.05 = 5%)
    private int quantity;      // Số lượng
    private String drinkName;  // Tên đồ uống (JOIN từ Drinks)

    // ✅ Hàm tính thành tiền sau khi giảm giá
    public double getAmount() {
        return unitPrice * quantity * (1 - discount);
    }

    @Override
    public String toString() {
        return "BillDetail{"
                + "id=" + id
                + ", billId=" + billId
                + ", drinkId='" + drinkId + '\''
                + ", drinkName='" + drinkName + '\''
                + ", unitPrice=" + unitPrice
                + ", discount=" + discount
                + ", quantity=" + quantity
                + ", amount=" + getAmount()
                + '}';
    }
}
