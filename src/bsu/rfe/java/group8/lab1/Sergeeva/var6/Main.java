package bsu.rfe.java.group8.lab1.Sergeeva.var6;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)  {

        Food[] breakfast = new Food[20];

        int quantity_food = 0;

        for (String arg: args) {

            String[] parts = arg.split("/");

            if (parts[0].equals("Сыр")) {
                breakfast[quantity_food] = new Cheese();
            } else
            if (parts[0].equals("Яблоко")) {
                breakfast[quantity_food] = new Apple(parts[1]);
            } else
            if (parts[0].equals("Кофе")) {
                breakfast[quantity_food] = new Coffee(parts[1]);
            }
            quantity_food++;
        }

        for (Food i: breakfast)
            if (i!=null)
                i.consume();
            else
                break;

        System.out.println("Сыров в завтраке " + Food.quantityFood(breakfast, new Cheese()));

        System.out.println("Всего хорошего!");
    }
}

