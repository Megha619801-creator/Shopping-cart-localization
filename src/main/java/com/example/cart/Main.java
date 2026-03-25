package com.example.cart;

import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Ensure UTF-8 input
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        Locale locale = Localization.selectLocale(scanner);
        ResourceBundle messages = ResourceBundle.getBundle("MessagesBundle", locale);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);

        System.out.println(messages.getString("enter.item.count"));
        int itemCount = readInt(scanner);

        List<Item> items = new ArrayList<>();

        for (int i = 1; i <= itemCount; i++) {
            System.out.println(messages.getString("enter.price") + " " + i + ":");
            double price = readDouble(scanner);

            System.out.println(messages.getString("enter.quantity") + " " + i + ":");
            int quantity = readInt(scanner);

            items.add(new Item(price, quantity));
        }

        double total = ShoppingCart.calculateCartTotal(items);

        System.out.println(messages.getString("total.cost") + " " + currencyFormat.format(total));
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
