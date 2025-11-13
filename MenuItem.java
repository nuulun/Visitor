package visitor;

public interface MenuItem {
    void accept(MenuVisitor visitor);
    String getName();
    double getPrice();
}
