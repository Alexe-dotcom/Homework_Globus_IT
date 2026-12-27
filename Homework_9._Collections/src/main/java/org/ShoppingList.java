package org;

import java.util.ArrayList;

public class ShoppingList {
    public static void main(String[] args) {
        ArrayList<String> shoppingList = new ArrayList<>();
        shoppingList.add("Кроксы");
        shoppingList.add("Сумка");
        shoppingList.add("Кроксы");
        shoppingList.add("Косметичка");
        shoppingList.add("Кроксы");

        System.out.println("До: " + shoppingList);

        for (int i = shoppingList.size() - 1; i >= 0; i--) {
            if (shoppingList.get(i).equals("Кроксы")) {
                shoppingList.remove(i);
            }
        }

        System.out.println("После: " + shoppingList);
    }
}