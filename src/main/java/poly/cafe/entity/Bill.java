package poly.cafe.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Bill {

    private Long id;
    private String username;
    private Integer cardId;

    @Builder.Default
    private Date checkin = new Date();

    private Date checkout;
    private int status;

    public enum Status {
        Servicing,  // đang phục vụ
        Completed,  // đã thanh toán
        Canceled    // đã hủy
    }

    @Override
    public String toString() {
        return "Bill{id=" + id +
               ", cardId=" + cardId +
               ", username='" + username + '\'' +
               ", status=" + status + '}';
    }
}
