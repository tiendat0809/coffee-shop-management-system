/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.List;
import poly.cafe.dao.CategoryDAO;
import poly.cafe.entity.Category;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

/**
 *
 * @author ASUS
 */
public class CategoryDAOImpl implements CategoryDAO {

    String insertSql = "INSERT INTO Categories(Id, Name) VALUES (?, ?)";
    String updateSql = "UPDATE Categories SET Name=? WHERE Id=?";
    String deleteSql = "DELETE FROM Categories WHERE Id=?";
    String selectAllSql = "SELECT * FROM Categories";
    String selectByIdSql = "SELECT * FROM Categories WHERE Id=?";
    String selectByNameSql = "SELECT * FROM Categories WHERE Name=?";

    @Override
    public Category create(Category entity) {
        XJdbc.executeUpdate(insertSql,
                entity.getId(),
                entity.getName());
        return entity;
    }

    @Override
    public void update(Category entity) {
        XJdbc.executeUpdate(updateSql,
                entity.getName(),
                entity.getId());
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Category> findAll() {
        return XQuery.getBeanList(Category.class, selectAllSql);
    }

    @Override
    public Category findById(String id) {
        return XQuery.getSingleBean(Category.class, selectByIdSql, id);
    }

    @Override
    public Category findByName(String name) {
        return XQuery.getSingleBean(Category.class, selectByNameSql, name);
    }
}
