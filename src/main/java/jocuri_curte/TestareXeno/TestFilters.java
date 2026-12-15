package jocuri_curte.TestareXeno;

import jocuri_curte.EquipmentFilters;
import jocuri_curte.Minge;
import jocuri_curte.Racheta;
import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestFilters {

    public static void main(String[] args) {

        List<Object> allEquipment = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            allEquipment.add(new EchipamentSportiv(
                    "Echipament" + i, "Brand" + i,
                    BigDecimal.valueOf(100 + i * 10), 1.0 + i, 10 + i));

            allEquipment.add(new Minge(
                    "Minge" + i, "Nike",
                    BigDecimal.valueOf(80 + i * 5), 0.45, 6,
                    "Fotbal", "5", "Piele sintetica", 68.0, true));

            allEquipment.add(new Racheta(
                    "Racheta" + i, "Wilson",
                    BigDecimal.valueOf(300 + i * 20), 0.30, 8,
                    "Tenis", "Grafit", 645.0, 11.0, true));
        }

        // Demo: one case with matches, one without, for each filter
        System.out.println("===== DEMO: PRICE RANGE =====");
        System.out.println("Range 100 - 130:");
        printResults(EquipmentFilters.filterByPriceRange(
                allEquipment, new BigDecimal("100"), new BigDecimal("130")));

        System.out.println("Range 1 - 5:");
        printResults(EquipmentFilters.filterByPriceRange(
                allEquipment, new BigDecimal("1"), new BigDecimal("5")));

        System.out.println("===== DEMO: BRAND AND AGE =====");
        System.out.println("Brand Nike, age 7:");
        printResults(EquipmentFilters.filterByBrandAndAge(allEquipment, "Nike", 7));

        System.out.println("Brand Nike, age 3:");
        printResults(EquipmentFilters.filterByBrandAndAge(allEquipment, "Nike", 3));

        // Console input
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== FILTER 1: PRICE RANGE =====");
        BigDecimal minPrice = readBigDecimal(scanner, "Minimum price: ");
        BigDecimal maxPrice = readBigDecimal(scanner, "Maximum price: ");
        printResults(EquipmentFilters.filterByPriceRange(allEquipment, minPrice, maxPrice));

        System.out.println("===== FILTER 2: BRAND AND AGE =====");
        String brand = readString(scanner, "Brand: ");
        int age = readInt(scanner, "User age: ");
        printResults(EquipmentFilters.filterByBrandAndAge(allEquipment, brand, age));

        scanner.close();
    }

    private static void printResults(List<EchipamentSportiv> results) {
        if (results.isEmpty()) {
            System.out.println("  No matching equipment found.\n");
            return;
        }
        for (EchipamentSportiv equipment : results) {
            System.out.println("  " + equipment);
        }
        System.out.println("  Total: " + results.size() + "\n");
    }

    private static String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readString(scanner, prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static BigDecimal readBigDecimal(Scanner scanner, String prompt) {
        while (true) {
            try {
                return new BigDecimal(readString(scanner, prompt).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
