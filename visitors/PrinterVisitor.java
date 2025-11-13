package visitor.visitors;


import visitor.MenuVisitor;
import visitor.menu.Dessert;
import visitor.menu.Drink;
import visitor.menu.Food;

public class PrinterVisitor implements MenuVisitor {

    @Override
    public void visit(Food food) {
        System.out.println("Food: " +  food.getName() + "  " + "Price: " + food.getPrice());
    }

    @Override
    public void visit(Drink drink) {

        System.out.println("Drink: " +  drink.getName() + "  " + "Price: " + drink.getPrice() + " (Alcoholic): "  + drink.isAlcoholic());


    }

    @Override
    public void visit(Dessert dessert) {
        System.out.println("Dessert: " + dessert.getName() + "  " + "Price: " + dessert.getPrice());
    }
}

