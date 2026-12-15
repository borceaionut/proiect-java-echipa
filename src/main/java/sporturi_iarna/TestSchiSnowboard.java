package sporturi_iarna;

import model.EchipamentSportiv;
import java.math.BigDecimal;
import java.util.Scanner;

public class TestSchiSnowboard {
    public static void main(String[] args) {

        // EchipamentSportiv
        EchipamentSportiv e1 = new EchipamentSportiv();

        EchipamentSportiv e2 = new EchipamentSportiv(
                "Casca", "Atomic",
                new BigDecimal("350.00"), 0.5, 10
        );

        EchipamentSportiv e3 = new EchipamentSportiv(e2);

        // Snowboard
        Snowboard sb1 = new Snowboard();

        Snowboard sb2 = new Snowboard(
                "Custom", "Burton",
                new BigDecimal("2200.00"), 3.0, 5,
                158.0, 255.0, "Camber", "All Mountain", true
        );

        Snowboard sb3 = new Snowboard(sb2);

        // Schi
        Schi s1 = new Schi();

        Schi s2 = new Schi(
                "Redster", "Atomic",
                new BigDecimal("1800.00"), 4.5, 8,
                170.0, 75.0, 14.5, "Slalom", true
        );

        Schi s3 = new Schi(s2);

        // Afisarea celor 9 obiecte
        System.out.println("=== ECHIPAMENT SPORTIV ===");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.println("\n=== SNOWBOARD ===");
        System.out.println(sb1);
        System.out.println(sb2);
        System.out.println(sb3);

        System.out.println("\n=== SCHI ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        // Vector cu 10 elemente - EchipamentSportiv
        Object[] echipamente = new Object[10];
        echipamente[0] = e1;
        echipamente[1] = e2;
        echipamente[2] = e3;
        echipamente[3] = new EchipamentSportiv("Ochelari schi", "Oakley", new BigDecimal("650.00"), 0.2, 10);
        echipamente[4] = new EchipamentSportiv("Manusi", "Salomon", new BigDecimal("220.00"), 0.25, 8);
        echipamente[5] = new EchipamentSportiv("Bete schi", "Leki", new BigDecimal("310.00"), 0.45, 10);
        echipamente[6] = new EchipamentSportiv("Clapari", "Tecnica", new BigDecimal("1450.00"), 3.8, 12);
        echipamente[7] = new EchipamentSportiv("Boti snowboard", "Burton", new BigDecimal("1250.00"), 2.1, 12);
        echipamente[8] = new EchipamentSportiv("Protectie spate", "Dainese", new BigDecimal("540.00"), 0.7, 12);
        echipamente[9] = new EchipamentSportiv("Rucsac avalansa", "Ortovox", new BigDecimal("1950.00"), 2.4, 16);

        // Vector cu 10 elemente - Snowboard
        Object[] snowboards = new Object[10];
        snowboards[0] = sb1;
        snowboards[1] = sb2;
        snowboards[2] = sb3;
        snowboards[3] = new Snowboard("Orca", "Lib Tech", new BigDecimal("3299.00"), 3.2, 16, 153.0, 267.0, "Hybrid", "Powder", false);
        snowboards[4] = new Snowboard("DOA", "CAPiTA", new BigDecimal("2599.50"), 2.9, 14, 156.0, 252.0, "Hybrid", "Freestyle", false);
        snowboards[5] = new Snowboard("Frontier", "Jones", new BigDecimal("2799.00"), 3.0, 15, 159.0, 255.0, "Hybrid", "Freeride", false);
        snowboards[6] = new Snowboard("Assassin", "Salomon", new BigDecimal("2650.00"), 2.95, 14, 156.0, 253.0, "Hybrid", "All Mountain", false);
        snowboards[7] = new Snowboard("Warpig", "Ride", new BigDecimal("2499.00"), 3.1, 15, 151.0, 265.0, "Flat", "All Mountain", false);
        snowboards[8] = new Snowboard("Team", "Nitro", new BigDecimal("2549.00"), 3.0, 14, 157.0, 252.0, "Camber", "All Mountain", true);
        snowboards[9] = new Snowboard("Process", "Burton", new BigDecimal("2399.00"), 2.85, 13, 155.0, 252.0, "Flying V", "Freestyle", true);

        // Vector cu 10 elemente - Schi
        Object[] schiuri = new Object[10];
        schiuri[0] = s1;
        schiuri[1] = s2;
        schiuri[2] = s3;
        schiuri[3] = new Schi("Hero Elite ST", "Rossignol", new BigDecimal("3899.00"), 4.0, 16, 167.0, 68.0, 13.0, "Slalom", true);
        schiuri[4] = new Schi("Supershape e-Speed", "Head", new BigDecimal("3599.50"), 4.1, 15, 170.0, 68.0, 14.0, "Piste", true);
        schiuri[5] = new Schi("QST 98", "Salomon", new BigDecimal("2999.00"), 3.9, 16, 176.0, 98.0, 16.0, "Freeride", false);
        schiuri[6] = new Schi("Mantra M6", "Volkl", new BigDecimal("3499.00"), 4.3, 16, 177.0, 96.0, 19.8, "All-Mountain", false);
        schiuri[7] = new Schi("Enforcer 94", "Nordica", new BigDecimal("3399.00"), 4.4, 16, 179.0, 94.0, 17.1, "All-Mountain", false);
        schiuri[8] = new Schi("Amphibio 16", "Elan", new BigDecimal("3199.00"), 4.0, 15, 172.0, 73.0, 15.7, "All-Mountain", true);
        schiuri[9] = new Schi("RC4 Worldcup SC", "Fischer", new BigDecimal("4150.00"), 4.1, 16, 165.0, 66.0, 13.0, "Slalom", true);

        // Parcurgerea si afisarea celor 3 vectori
        System.out.println("\n=== VECTOR ECHIPAMENT SPORTIV (10 ELEMENTE) ===");
        afiseazaVector(echipamente);

        System.out.println("\n=== VECTOR SNOWBOARD (10 ELEMENTE) ===");
        afiseazaVector(snowboards);

        System.out.println("\n=== VECTOR SCHI (10 ELEMENTE) ===");
        afiseazaVector(schiuri);

        // Task saptamana 16.12.2026: filtrare dupa 2 conditii introduse de utilizator
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== FILTRARE SNOWBOARD ===");
        System.out.print("Lungime minima placa (cm, ex: 155): ");
        double lungimeMinima = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Include legaturi? (true / false): ");
        boolean cuLegaturi = Boolean.parseBoolean(scanner.nextLine().trim());

        filtreazaSnowboard(snowboards, lungimeMinima, cuLegaturi);

        System.out.println("\n=== FILTRARE SCHI ===");
        System.out.print("Tip schi (ex: Slalom, All-Mountain, Piste, Freeride): ");
        String tipSchi = scanner.nextLine().trim();

        System.out.print("Raza maxima de viraj (m, ex: 16): ");
        double razaMaxima = Double.parseDouble(scanner.nextLine().trim());

        filtreazaSchi(schiuri, tipSchi, razaMaxima);

        scanner.close();
    }

    private static void afiseazaVector(Object[] elemente) {
        for (int i = 0; i < elemente.length; i++) {
            System.out.println((i + 1) + ". " + elemente[i]);
        }
    }

    // Metoda 1: parcurge vectorul si afiseaza instantele Snowboard care satisfac 2 conditii
    public static void filtreazaSnowboard(Object[] snowboards, double lungimeMinimaCm, boolean cuLegaturi) {
        boolean gasit = false;
        for (Object obj : snowboards) {
            if (obj instanceof Snowboard sb) {
                if (sb.getBoardLengthCm() >= lungimeMinimaCm && sb.isIncludesBindings() == cuLegaturi) {
                    System.out.println(sb);
                    gasit = true;
                }
            }
        }
        if (!gasit) {
            System.out.println("Niciun snowboard nu indeplineste ambele conditii.");
        }
    }

    // Metoda 2: parcurge vectorul si afiseaza instantele Schi care satisfac 2 conditii
    public static void filtreazaSchi(Object[] schiuri, String tipSchi, double razaMaximaM) {
        boolean gasit = false;
        for (Object obj : schiuri) {
            if (obj instanceof Schi s) {
                if (s.getSkiType().equalsIgnoreCase(tipSchi) && s.getTurnRadiusM() <= razaMaximaM) {
                    System.out.println(s);
                    gasit = true;
                }
            }
        }
        if (!gasit) {
            System.out.println("Niciun schi nu indeplineste ambele conditii.");
        }
    }
}
