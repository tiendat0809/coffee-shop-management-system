package poly.cafe.dao.impl;

import java.util.List;
import poly.cafe.dao.UserDAO;
import poly.cafe.entity.User;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class UserDAOImpl implements UserDAO {

    String createSql = "INSERT INTO [Users](Username, Password, Fullname, Photo, Manager, Enabled) VALUES(?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE [Users] SET Password=?, Fullname=?, Photo=?, Manager=?, Enabled=? WHERE Username=?";
    String deleteSql = "DELETE FROM [Users] WHERE Username=?";
    String findAllSql = "SELECT * FROM [Users]";
    String findByIdSql = "SELECT * FROM [Users] WHERE Username=?";

    @Override
    public User create(User entity) {
        Object[] values = {
            entity.getUsername(),
            entity.getPassword(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager(),
            entity.isEnabled()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(User entity) {
        Object[] values = {
            entity.getPassword(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager(),
            entity.isEnabled(),
            entity.getUsername()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<User> findAll() {
        return XQuery.getBeanList(User.class, findAllSql);
    }

    @Override
    public User findById(String id) {
        return XQuery.getSingleBean(User.class, findByIdSql, id);
    }
}
