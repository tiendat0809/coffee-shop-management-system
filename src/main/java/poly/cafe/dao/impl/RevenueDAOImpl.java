package poly.cafe.dao.impl;

import java.util.Date;
import java.util.List;
import poly.cafe.dao.RevenueDAO;
import poly.cafe.entity.Revenue.ByCategory;
import poly.cafe.entity.Revenue.ByUser;
import poly.cafe.util.XQuery;

public class RevenueDAOImpl implements RevenueDAO {

    @Override
    public List<ByCategory> getByCategory(Date begin, Date end) {
        String sql = """
            SELECT 
                category.Name AS Category,
                SUM(detail.UnitPrice * detail.Quantity * (1 - detail.Discount)) AS Revenue,
                SUM(detail.Quantity) AS Quantity,
                MIN(detail.UnitPrice) AS MinPrice,
                MAX(detail.UnitPrice) AS MaxPrice,
                AVG(detail.UnitPrice) AS AvgPrice
            FROM BillDetails detail
                JOIN Drinks drink ON drink.Id = detail.DrinkId
                JOIN Categories category ON category.Id = drink.CategoryId
                JOIN Bills bill ON bill.Id = detail.BillId
            WHERE bill.Status = 1
              AND bill.Checkout IS NOT NULL
              AND bill.Checkout >= ?
              AND bill.Checkout < DATEADD(day, 1, ?)
            GROUP BY category.Name
            ORDER BY Revenue DESC
        """;

        return XQuery.getBeanList(ByCategory.class, sql, begin, end);
    }

    @Override
    public List<ByUser> getByUser(Date begin, Date end) {
        String sql = """
            SELECT 
                bill.Username AS [User],
                SUM(detail.UnitPrice * detail.Quantity * (1 - detail.Discount)) AS Revenue,
                COUNT(DISTINCT detail.BillId) AS Quantity,
                MIN(bill.Checkin) AS FirstTime,
                MAX(bill.Checkin) AS LastTime
            FROM BillDetails detail
                JOIN Bills bill ON bill.Id = detail.BillId
            WHERE bill.Status = 1
              AND bill.Checkout IS NOT NULL
              AND bill.Checkout >= ?
              AND bill.Checkout < DATEADD(day, 1, ?)
            GROUP BY bill.Username
            ORDER BY Revenue DESC
        """;

        return XQuery.getBeanList(ByUser.class, sql, begin, end);
    }
}
