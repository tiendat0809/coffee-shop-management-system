package poly.cafe.dao.impl;

import java.util.Date;
import java.util.List;
import poly.cafe.dao.BillDAO;
import poly.cafe.entity.Bill;
import poly.cafe.util.XAuth;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class BillDAOImpl implements BillDAO {

    String createSql = "INSERT INTO Bills(Username, CardId, Checkin, Checkout, Status) VALUES(?, ?, ?, ?, ?)";
    String updateSql = "UPDATE Bills SET Username=?, CardId=?, Checkin=?, Checkout=?, Status=? WHERE Id=?";
    String deleteSql = "DELETE FROM Bills WHERE Id=?";
    String findAllSql = "SELECT * FROM Bills";
    String findByIdSql = "SELECT * FROM Bills WHERE Id=?";
    String findByUsernameSql = "SELECT * FROM Bills WHERE Username=?";
    String findByCardIdSql = "SELECT * FROM Bills WHERE CardId=?";

    // ✅ Sửa lỗi: lọc ngày tính cả trong ngày kết thúc
    String findByTimeRangeSql = """
        SELECT * FROM Bills
        WHERE Checkin >= ? AND Checkin < DATEADD(day, 1, ?)
    """;

    @Override
    public Bill create(Bill entity) {
        String sql = "INSERT INTO Bills (Username, CardId, Checkin, Checkout, Status) OUTPUT INSERTED.Id VALUES (?, ?, ?, ?, ?)";
        Long id = ((Number) XQuery.getSingleValue(sql,
                entity.getUsername(),
                entity.getCardId(),
                entity.getCheckin(),
                entity.getCheckout(),
                entity.getStatus()
        )).longValue();
        entity.setId(id);
        return entity;
    }

    @Override
    public void update(Bill entity) {
        Object[] values = {
            entity.getUsername(),
            entity.getCardId(),
            entity.getCheckin(),
            entity.getCheckout(),
            entity.getStatus(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Bill> findAll() {
        return XQuery.getBeanList(Bill.class, findAllSql);
    }

    @Override
    public Bill findById(Long id) {
        return XQuery.getSingleBean(Bill.class, findByIdSql, id);
    }

    @Override
    public List<Bill> findByUsername(String username) {
        return XQuery.getBeanList(Bill.class, findByUsernameSql, username);
    }

    @Override
    public List<Bill> findByCardId(Integer cardId) {
        return XQuery.getBeanList(Bill.class, findByCardIdSql, cardId);
    }

    @Override
    public List<Bill> findByTimeRange(Date begin, Date end) {
        return XQuery.getBeanList(Bill.class, findByTimeRangeSql, begin, end);
    }

    @Override
    public Bill findServicingByCardId(Integer cardId) {
        String sql = "SELECT * FROM Bills WHERE CardId=? AND Status=0";
        return XQuery.getSingleBean(Bill.class, sql, cardId);
    }

    public Bill openBillForCard(Integer cardId) {
        Bill newBill = new Bill();
        newBill.setCardId(cardId);
        newBill.setCheckin(new Date());
        newBill.setStatus(0);
        newBill.setUsername(XAuth.user.getUsername());
        return this.create(newBill);
    }

    @Override
    public List<Bill> findByUserAndTimeRange(String username, Date begin, Date end) {
        String sql = """
            SELECT * FROM Bills
            WHERE Username=? AND Checkin >= ? AND Checkin < DATEADD(day, 1, ?)
        """;
        return XQuery.getBeanList(Bill.class, sql, username, begin, end);
    }

    @Override
    public List<Bill> findByStatus(int status) {
        String sql = "SELECT * FROM Bills WHERE Status = ?";
        return XQuery.getBeanList(Bill.class, sql, status);
    }

}
