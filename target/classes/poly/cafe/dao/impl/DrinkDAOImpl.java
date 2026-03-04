package poly.cafe.dao.impl;

import java.util.List;
import java.util.Map;

import poly.cafe.dao.DrinkDAO;
import poly.cafe.dto.DrinkDTO;
import poly.cafe.entity.Drink;
import poly.cafe.entity.User;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

/**
 *
 * @author ASUS
 */
public class DrinkDAOImpl implements DrinkDAO {

    String createSql = "INSERT INTO Drinks(Id, Name, UnitPrice, Discount, Image, Available, CategoryId) VALUES(?, ?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE Drinks SET Name=?, UnitPrice=?, Discount=?, Image=?, Available=?, CategoryId=? WHERE Id=?";
    String deleteSql = "DELETE FROM Drinks WHERE Id=?";
    String findAllSql = "SELECT * FROM Drinks";
    String findByIdSql = "SELECT * FROM Drinks WHERE Id=?";
    String findByCategoryIdSql = "SELECT * FROM Drinks WHERE CategoryId=?";

    // JOIN thêm Category để lấy cả tên loại
    String findAllWithCategorySql
            = "SELECT d.Id, d.Name, d.UnitPrice, d.Discount, d.Image, d.Available, "
            + "d.CategoryId, c.Name AS categoryName "
            + "FROM Drinks d JOIN Category c ON d.CategoryId = c.Id";

    @Override
    public Drink create(Drink entity) {
        Object[] values = {
            entity.getId(),
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Drink entity) {
        Object[] values = {
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId(),
            entity.getId() // WHERE Id=?
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Drink> findAll() {
        return XQuery.getBeanList(Drink.class, findAllSql);
    }

    @Override
    public Drink findById(String id) {
        return XQuery.getSingleBean(Drink.class, findByIdSql, id);
    }

    @Override
    public List<Drink> findByCategoryId(String categoryId) {
        return XQuery.getBeanList(Drink.class, findByCategoryIdSql, categoryId);
    }

    // lấy danh sách DrinkDTO (có cả tên Category)
    public List<DrinkDTO> findAllWithCategory() {
        return XQuery.getBeanList(DrinkDTO.class, findAllWithCategorySql);
    }
}
