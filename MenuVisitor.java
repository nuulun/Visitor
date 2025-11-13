package visitor;


import visitor.menu.Dessert;
import visitor.menu.Drink;
import visitor.menu.Food;

public interface MenuVisitor {
    void visit(Food food);
    void visit(Drink drink);
    void visit(Dessert dessert);
}
