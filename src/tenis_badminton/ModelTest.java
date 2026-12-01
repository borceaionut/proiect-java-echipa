package tenis_badminton;

import java.io.File;
import java.math.BigDecimal;
import java.util.Locale;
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
//                if (maxPrice == null || paleta.getPrice().compareTo(maxPrice) > 0) {
//                    maxPrice = paleta.getPrice();
//                    maxPriceIndex = i;
//                }
//
//                if (maxWeightIndex == -1 || paleta.getWeightKg() > maxWeight) {
//                    maxWeight = paleta.getWeightKg();
//                    maxWeightIndex = i;
//                }
//            }
//        }
//        if (maxPrice != null) {
//            if (maxWeight != 0.0) {
//                System.out.println("palete[" + maxPriceIndex + "] max price: " + maxPrice + " RON");
//                System.out.println("palete[" + maxWeightIndex + "] max weight: " + maxWeight + " kg");
//            }
//        }
//    }
//
//    private static void maxWidthHeight(Object[] collection) {
//        double maxWidth = 0.0;
//        double maxHeight = 0.0;
//        int maxWidthIndex = -1;
//        int maxHeightIndex = -1;
//
//        for (int i = 0; i < collection.length; i++) {
//            if (collection[i] instanceof Fileu fileu) {
//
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

    private static void showPaleteConditions(Object[] collection, BigDecimal maxPrice, double maxKG){
        boolean found = false;
        for (int i = 0; i < collection.length; i++){
            if (collection[i] instanceof Paleta paleta){
                if (paleta.getPrice().compareTo(maxPrice) <= 0 && paleta.getWeightKg() <= maxKG){
                    System.out.println("palete[" + i + "] = " + paleta);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No paddles match the conditions.");
        }
    }

    private static void showFileuConditions(Object[] collection, double maxWidth, double maxHeight) {
        boolean found = false;
        for (int i = 0; i < collection.length; i++) {
            if (collection[i] instanceof Fileu fileu) {
                if (fileu.getHeightM() <= maxHeight && fileu.getWidthM() <= maxWidth) {
                    System.out.println("fileu[" + i + "] = " + fileu);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No nets match the conditions.");
        }
    }
    void main(){
        Object[] palete = new Object[10];
        Object[] fileu = new Object[10];

//        EchipamentSportiv equipment1 = new EchipamentSportiv();
//        EchipamentSportiv equipment2 = new EchipamentSportiv(
//                "Ball", "Random", new BigDecimal("49.99"), 0.45, 8
//    );
//        EchipamentSportiv equipment3 = new EchipamentSportiv(equipment2);

        for (int i = 0; i < 10; i++) {
            palete[i] = new Paleta(
                    "Paleta " + (i + 1), "Butterfly",
                    BigDecimal.valueOf(100 + i), 0.18, 8,
                    "Wood and carbon", "Flared", 2.0, 5, false
            );

            fileu[i] = new Fileu(
                    "Fileu " + (i + 1), "Yonex",
                    BigDecimal.valueOf(80 + i), 0.70, 8,
                    "Badminton", 6.10, 0.76, "Nylon", true
            );
        }
//        palete[0] = new Paleta();

//        Paleta paleta1 = new Paleta(
//                "Table tennis paddle", "Duper",
//                new BigDecimal("59.99"), 0.65, 2,
//                "Wood and carbon", "Tight", 2.0, 8, true
//        );
//
//        palete[1] = paleta1;
//        palete[2] = new Paleta(paleta1);

        palete[4] = new Paleta(
                "Table tennis paddle", "Duper",
                new BigDecimal("199.99"), 0.25, 2,
                "Wood and carbon", "Tight", 2.0, 8, true
        );

//        fileu[0] = new Fileu();
//
//        Fileu fileu1 = new Fileu(
//                "Tennis web", "SuperWeb",
//                new BigDecimal("34.99"), 0.15, 4,
//                "Tennis", 6.50, 0.76,"Nylon", false
//        );
//
//        fileu[1] = fileu1;
//        fileu[2] = new Fileu(fileu1);


        fileu[4] = new Fileu(
                "Tennis web", "SuperWeb",
                new BigDecimal("34.99"), 0.15, 4,
                "Tennis", 7.50, 1.76,"Nylon", false
        );


//
//        System.out.println("Paleta collection:");
//        showAll(palete);
//
//        System.out.println("Fileu collection:");
//        showAll(fileu);

        System.out.println("********************");

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Max price for paleta: ");
        BigDecimal userPrice = scanner.nextBigDecimal();
        System.out.print("Max weight for paleta (kg): ");
        double userWeight = scanner.nextDouble();

        showPaleteConditions(palete, userPrice, userWeight);
        System.out.print("Max width for fileu (m): ");
        double userWidth = scanner.nextDouble();
        System.out.print("Max height for fileu (m): ");
        double userHeight = scanner.nextDouble();
        showFileuConditions(fileu, userWidth, userHeight);

//        System.out.println("Equipment 1 = " + equipment1);
//        System.out.println("Equipment 2 = " +equipment2);
//        System.out.println("Equipment 2 = " +equipment3);
//
//        System.out.println("Paleta 1 = " + paleta1);
//        System.out.println("Paleta 2 = " + paleta2);
//        System.out.println("Paleta 3 = " + paleta3);
//
//        System.out.println("Fileu 1 = " + fileu1);
//        System.out.println("Fileu 2 = " + fileu2);
//        System.out.println("Fileu 3 = " +fileu3);




    }

}
