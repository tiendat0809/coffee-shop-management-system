package poly.cafe.interfaces;

public interface CrudController<Entity> {

    void open();

    void setForm(Entity entity);

    Entity getForm();

    void fillToTable();

    void edit();

    void create();

    void update();

    void delete();

    void clear();

    void setEditable(boolean editable);

    void checkAll();

    void uncheckAll();

    void deleteCheckedItems();

    void moveFirst();

    void movePrevious();

    void moveNext();

    void moveLast();

    void moveTo(int index);
}
