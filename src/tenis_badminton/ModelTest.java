package tenis_badminton;
import javax.swing.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class ModelTest {
    private static void showAll(Object[] collection) {
        for (Object object : collection) {
            System.out.println(object);
        }
    }

//    private static void maxPriceWeight(Object[] collection) {
//        BigDecimal maxPrice = null;
//        double maxWeight = 0.0;
//        int maxPriceIndex = -1;
//        int maxWeightIndex = -1;
//
//        for (int i = 0; i < collection.length; i++) {
//            if (collection[i] instanceof Paleta paleta) {
//                BigDecimal price = paleta.getPrice();
//                if (price != null && (maxPrice == null || price.compareTo(maxPrice) > 0)) {
//                    maxPrice = price;
//                    maxPriceIndex = i;
//                }
//
//                if (maxWeightIndex == -1 || paleta.getWeightKg() > maxWeight) {
//                    maxWeight = paleta.getWeightKg();
//                    maxWeightIndex = i;
//                }
//            }
//        }
//
//        if (maxPriceIndex != -1) {
//            System.out.println("palete[" + maxPriceIndex + "] max price: " + maxPrice + " RON");
//        }
//        if (maxWeightIndex != -1) {
//            System.out.println("palete[" + maxWeightIndex + "] max weight: " + maxWeight + " kg");
//        }
//    }


//    private static void maxWidthHeight(Object[] collection) {
//        double maxWidth = 0.0;
//        double maxHeight = 0.0;
//        int maxWidthIndex = -1;
//        int maxHeightIndex = -1;
//
//        for (int i = 0; i < collection.length; i++) {
//            if (collection[i] instanceof Fileu fileu) {
//                if (maxWidthIndex == -1 || fileu.getWidthM() > maxWidth) {
//                    maxWidth = fileu.getWidthM();
//                    maxWidthIndex = i;
//                }
//
//                if (maxHeightIndex == -1 || fileu.getHeightM() > maxHeight) {
//                    maxHeight = fileu.getHeightM();
//                    maxHeightIndex = i;
//                }
//            }
//        }
//
//        if (maxWidthIndex != -1) {
//            System.out.println("fileu[" + maxWidthIndex + "] max width: " + maxWidth + " m");
//            System.out.println("fileu[" + maxHeightIndex + "] max height: " + maxHeight + " m");
//        }
//    }

    private static void showPaleteConditions(Object[] collection, BigDecimal maxPrice, double maxKG, String material) {
        String targetMaterial = material == null ? "" : material.trim();
        boolean found = false;
        for (int i = 0; i < collection.length; i++) {
            if (collection[i] instanceof Paleta paleta) {
                BigDecimal price = paleta.getPrice();
                String bladeMaterial = paleta.getBladeMaterial() == null ? "" : paleta.getBladeMaterial().trim();
                if (price != null && price.compareTo(maxPrice) <= 0
                        && paleta.getWeightKg() <= maxKG
                        && bladeMaterial.equalsIgnoreCase(targetMaterial)) {
                    System.out.println("palete[" + i + "] = " + paleta);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No paddles match the conditions");
        }
    }

    private static void showFileuConditions(Object[] collection, double maxWidth, double maxHeight, String meshMaterial) {
        String targetMaterial = meshMaterial == null ? "" : meshMaterial.trim();
        boolean found = false;
        for (int i = 0; i < collection.length; i++) {
            if (collection[i] instanceof Fileu fileu) {
                String currentMaterial = fileu.getMeshMaterial() == null ? "" : fileu.getMeshMaterial().trim();
                if (fileu.getHeightM() <= maxHeight
                        && fileu.getWidthM() <= maxWidth
                        && currentMaterial.equalsIgnoreCase(targetMaterial)) {
                    System.out.println("fileu[" + i + "] = " + fileu);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No nets match the conditions");
        }
    }

    private static BigDecimal readBigDecimal(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid decimal value (e.g. 150.00).");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid decimal value (e.g. 0.25).");
            }
        }
    }

    void main() {
        Object[] palete = new Object[10];
        Object[] fileu = new Object[10];

        for (int i = 0; i < 10; i++) {
            palete[i] = new Paleta(
                    "Paleta " + (i + 1), "Butterfly",
                    BigDecimal.valueOf(100 + i), 0.18, 8,
                    i % 2 == 0 ? "Wood and carbon" : "Wood", "Flared", 2.0, 5, false
            );

            fileu[i] = new Fileu(
                    "Fileu " + (i + 1), "Yonex",
                    BigDecimal.valueOf(80 + i), 0.70, 8,
                    "Badminton", 6.10, 0.76, i % 2 == 0 ? "Nylon" : "Polyester", true
            );
        }

        palete[4] = new Paleta(
                "Table tennis paddle", "Duper",
                new BigDecimal("199.99"), 0.25, 2,
                "Wood and carbon", "Tight", 2.0, 8, true
        );

        fileu[4] = new Fileu(
                "Tennis web", "SuperWeb",
                new BigDecimal("34.99"), 0.15, 4,
                "Tennis", 7.50, 1.76, "Nylon", false
        );

//        System.out.println("Paleta collection:");
//        showAll(palete);
//
//        System.out.println();
//        System.out.println("Fileu collection:");
//        showAll(fileu);
//
//
//        System.out.println("*********************");
//
//        try (Scanner scanner = new Scanner(System.in)) {
//            BigDecimal userPrice = readBigDecimal(scanner, "Max price for paleta: ");
//            double userWeight = readDouble(scanner, "Max weight for paleta (kg): ");
//
//            System.out.print("Blade material: ");
//            String userMaterial = scanner.nextLine();
//            showPaleteConditions(palete, userPrice, userWeight, userMaterial);
//
//            double userWidth = readDouble(scanner, "Max width for fileu (m): ");
//            double userHeight = readDouble(scanner, "Max height for fileu (m): ");
//            System.out.print("Type a material: ");
//            String userMeshMaterial = scanner.nextLine();
//            showFileuConditions(fileu, userWidth, userHeight, userMeshMaterial);
//        }

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new EquipmentGui(palete, fileu).setVisible(true));
    }
}