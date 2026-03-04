package poly.cafe.dao.impl;

import java.util.List;
import poly.cafe.dao.BillDetailDAO;
import poly.cafe.entity.BillDetail;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class BillDetailsDAOImpl implements BillDetailDAO {

    private final String createSql = """
        INSERT INTO BillDetails(BillId, DrinkId, UnitPrice, Discount, Quantity)
        VALUES(?, ?, ?, ?, ?)
    """;

    private final String updateSql = """
        UPDATE BillDetails
        SET BillId = ?, DrinkId = ?, UnitPrice = ?, Discount = ?, Quantity = ?
        WHERE Id = ?
    """;

    private final String deleteSql = "DELETE FROM BillDetails WHERE Id = ?";

    private final String findAllSql = """
        SELECT
            bd.Id AS id,
            bd.BillId AS billid,
            bd.DrinkId AS drinkid,
            bd.UnitPrice AS unitprice,
            bd.Discount AS discount,
            bd.Quantity AS quantity,
            d.Name AS drinkname
        FROM BillDetails bd
        JOIN Drinks d ON d.Id = bd.DrinkId
            private final String createSql = \"""
                INSERT INTO BillDetails(BillId, DrinkId, UnitPrice, Discount, Quantity)
                VALUES(?, ?, ?, ?, ?)
            \""";
        
            private final String updateSql = \"""
                UPDATE BillDetails
                SET BillId = ?, DrinkId = ?, UnitPrice = ?, Discount = ?, Quantity = ?
                WHERE Id = ?
            \""";
        
            private final String deleteSql = "DELETE FROM BillDetails WHERE Id = ?";
        
            private final String findAllSql = \"""
                SELECT
                    bd.Id AS id,
                    bd.BillId AS billid,
                    bd.DrinkId AS drinkid,
                    bd.UnitPrice AS unitprice,
    """;

    private final String findByIdSql = """
        SELECT
            bd.Id AS id,
            bd.BillId AS billid,
            bd.DrinkId AS drinkid,
            bd.UnitPrice AS unitprice,
            bd.Discount AS discount,
            bd.Quantity AS quantity,
            d.Name AS drinkname
        FROM BillDetails bd
        JOIN Drinks d ON d.Id = bd.DrinkId
        WHERE bd.Id = ?
    """;

    private final String findByBillIdSql = """
        SELECT
            bd.Id AS id,
            bd.BillId AS billId,
            bd.DrinkId AS drinkId,
            bd.UnitPrice AS unitPrice,
            bd.Discount AS discount,
            bd.Quantity AS quantity,
            d.Name AS drinkName
        FROM BillDetails bd
        JOIN Drinks d ON d.Id = bd.DrinkId
        WHERE bd.BillId = ?
    """;

    private final String findByDrinkIdSql = """
        SELECT
            bd.Id AS id,
            bd.BillId AS billid,
            bd.DrinkId AS drinkid,
            bd.UnitPrice AS unitprice,
            bd.Discount AS discount,
            bd.Quantity AS quantity,
            d.Name AS drinkname
        FROM BillDetails bd
        JOIN Drinks d ON d.Id = bd.DrinkId
        WHERE bd.DrinkId = ?
    """;

    @Override
    public List<BillDetail> findByBillId(Long billId) {
        return XQuery.getBeanList(BillDetail.class, findByBillIdSql, billId);
    }

    @Override
    public List<BillDetail> findByDrinkId(String drinkId) {
        return XQuery.getBeanList(BillDetail.class, findByDrinkIdSql, drinkId);
    }

    @Override
    public BillDetail create(BillDetail entity) {
        Object[] values = {
            entity.getBillId(),
            entity.getDrinkId(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getQuantity()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(BillDetail entity) {
        Object[] values = {
            entity.getBillId(),
            entity.getDrinkId(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getQuantity(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<BillDetail> findAll() {
        return XQuery.getBeanList(BillDetail.class, findAllSql);
    }

    @Override
    public BillDetail findById(Long id) {
        return XQuery.getSingleBean(BillDetail.class, findByIdSql, id);
    }
}
