package visitor.visitors;


import visitor.MenuVisitor;
import visitor.menu.Dessert;
import visitor.menu.Drink;
import visitor.menu.Food;

public class CalculatorVisitor implements MenuVisitor {
    private double total = 0.0;

    @Override
    public void visit(Food food) {
        total += food.getPrice();
    }

    @Override
    public void visit(Drink drink) {
        double price = drink.getPrice();
        // Add 10% tax for alcoholic drinks
        if (drink.isAlcoholic()) {
            price *= 1.10;
        }
        total += price;
    }

    @Override
    public void visit(Dessert dessert) {
        total += dessert.getPrice() * 0.95; // 5% dessert discount
    }

    public double getTotal() {
        return total;
    }
}

