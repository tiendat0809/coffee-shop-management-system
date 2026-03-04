package poly.cafe.interfaces;

import poly.cafe.entity.Bill;

public interface BillController extends CrudController<Bill> {

    void fillBillDetails();

    void selectTimeRange();

    void setBill(Bill bill); // truyền bill vào form

    void open();

    void close();

    void showDrinkJDialog();

    void removeDrinks();

    void updateQuantity();

    void checkout();

    void cancel();
}
