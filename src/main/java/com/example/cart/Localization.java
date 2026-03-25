package com.example.cart;

import java.util.Locale;
import java.util.Scanner;

public class Localization {

    public static Locale selectLocale(Scanner scanner) {
        System.out.println("Select language / Valitse kieli / Välj språk / 言語を選択してください:");
        System.out.println("1) English");
        System.out.println("2) Suomi (Finnish)");
        System.out.println("3) Svenska (Swedish)");
        System.out.println("4) 日本語 (Japanese)");

        int choice = 1;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ignored) {
        }

        return switch (choice) {
            case 2 -> new Locale("fi", "FI");
            case 3 -> new Locale("sv", "SE");
            case 4 -> new Locale("ja", "JP");
            default -> new Locale("en", "US");
        };
    }
}
