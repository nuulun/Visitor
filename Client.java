package visitor;


import visitor.menu.Dessert;
import visitor.menu.Drink;
import visitor.menu.Food;
import visitor.visitors.CalculatorVisitor;
import visitor.visitors.PrinterVisitor;

public class Client {




    public static void main(String[] args) {
        MenuVisitor printer = new PrinterVisitor();
        CalculatorVisitor calculator = new CalculatorVisitor();

        MenuItem burger = new Food("Burger", 8.50);
        burger.accept(printer);
        burger.accept(calculator);

        MenuItem cola = new Drink("Cola", 2.00, false);
        cola.accept(printer);
        cola.accept(calculator);

        MenuItem wine =  new Drink("Wine", 6.50, true);
        wine.accept(printer);
        wine.accept(calculator);

        MenuItem cake = new Dessert("Cake", 4.00);
        cake.accept(printer);
        cake.accept(calculator);
        System.out.println(calculator.getTotal());

    }
}
