package poly.cafe.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class TimeRange {

    private Date begin;
    private Date end;

    // ===== Constructor mới nhận chuỗi từ người dùng =====
    public TimeRange(String beginStr, String endStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        this.begin = sdf.parse(beginStr);
        this.end = sdf.parse(endStr);
    }

    // ===== Kiểm tra định dạng và logic =====
    public static boolean isValidFormat(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return false;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            sdf.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static String getFormatError(String beginStr, String endStr) {
        if (!isValidFormat(beginStr)) return "Ngày bắt đầu sai định dạng (yyyy-MM-dd)";
        if (!isValidFormat(endStr)) return "Ngày kết thúc sai định dạng (yyyy-MM-dd)";
        return null;
    }

    // ===== Các phạm vi tự động =====
    public static TimeRange today() {
        LocalDate now = LocalDate.now();
        Date begin = Date.from(now.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(now.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        return new TimeRange(begin, end);
    }

    public static TimeRange thisWeek() {
        LocalDate now = LocalDate.now();
        LocalDate beginDate = now.minusDays(now.getDayOfWeek().getValue() - 1);
        LocalDate endDate = beginDate.plusDays(6);
        Date begin = Date.from(beginDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(endDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        return new TimeRange(begin, end);
    }

    public static TimeRange thisMonth() {
        LocalDate now = LocalDate.now();
        LocalDate beginDate = now.withDayOfMonth(1);
        LocalDate endDate = now.withDayOfMonth(now.lengthOfMonth());
        Date begin = Date.from(beginDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(endDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        return new TimeRange(begin, end);
    }

    public static TimeRange thisQuarter() {
        LocalDate now = LocalDate.now();
        int firstMonth = now.getMonth().firstMonthOfQuarter().getValue();
        LocalDate beginDate = now.withMonth(firstMonth).withDayOfMonth(1);
        LocalDate endDate = beginDate.plusMonths(3).minusDays(1);
        Date begin = Date.from(beginDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(endDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        return new TimeRange(begin, end);
    }

    public static TimeRange thisYear() {
        LocalDate now = LocalDate.now();
        LocalDate beginDate = now.withMonth(1).withDayOfMonth(1);
        LocalDate endDate = now.withMonth(12).withDayOfMonth(31);
        Date begin = Date.from(beginDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(endDate.atTime(LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant());
        return new TimeRange(begin, end);
    }
}
