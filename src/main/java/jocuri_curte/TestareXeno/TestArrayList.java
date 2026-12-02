package jocuri_curte.TestareXeno;

import jocuri_curte.Minge;
import jocuri_curte.Racheta;
import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.ArrayList;

public class TestArrayList {

    public static void main(String[] args) {

        ArrayList<Object> echipamente = new ArrayList<>();
        ArrayList<Object> mingi = new ArrayList<>();
        ArrayList<Object> rachete = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {

            echipamente.add(
                    new EchipamentSportiv(
                            "Echipament" + i,
                            "Brand" + i,
                            BigDecimal.valueOf(100 + i * 10),
                            1.0 + i,
                            10 + i
                    )
            );

            mingi.add(
                    new Minge(
                            "Minge" + i,
                            "Nike",
                            BigDecimal.valueOf(80 + i * 5),
                            0.45,
                            6,
                            "Fotbal",
                            "5",
                            "Piele sintetica",
                            68.0,
                            true
                    )
            );

            rachete.add(
                    new Racheta(
                            "Racheta" + i,
                            "Wilson",
                            BigDecimal.valueOf(300 + i * 20),
                            0.30,
                            8,
                            "Tenis",
                            "Grafit",
                            645.0,
                            11.0,
                            true
                    )
            );
        }

        System.out.println("===== COLECTIE ECHIPAMENT SPORTIV =====");
        for (Object obj : echipamente) {
            System.out.println(obj);
        }

        System.out.println("\n===== COLECTIE MINGI =====");
        for (Object obj : mingi) {
            System.out.println(obj);
        }

        System.out.println("\n===== COLECTIE RACHETE =====");
        for (Object obj : rachete) {
            System.out.println(obj);
        }
    }
}