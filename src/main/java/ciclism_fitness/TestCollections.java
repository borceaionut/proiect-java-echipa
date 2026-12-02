package ciclism_fitness;

import model.EchipamentSportiv;
import java.math.BigDecimal;
import java.util.ArrayList;
public class TestCollections {
    public static void main(String[] args){

        ArrayList<Object> equipments = new ArrayList<>();
        ArrayList<Object> treadmills = new ArrayList<>();
        ArrayList<Object> bikes = new ArrayList<>();

        // Equipment Array
        for (int i = 0; i < 10; i++){
            EchipamentSportiv equipment = new EchipamentSportiv(
                    "Equipment " + (i + 1),
                    "Adidas",
                    BigDecimal.valueOf(200 + i * 50),
                    5.0 + i,
                    12
            );
            equipments.add(equipment);
        }

        System.out.println("\n=== EchipamentSportiv ===");

        for (Object element : equipments){
            System.out.println(element);
        }

        // Treadmills Array

        for (int i = 0; i < 10; i++){
            BandaAlergare treadmill = new BandaAlergare(
                    15.0 + i,
                    10.0 + i,
                    1.5 + i,
                    120 + i,
                    true,
                    "Runner " + (i + 1),
                    "Technogym",
                    BigDecimal.valueOf(4500 + i * 250),
                    75.5 + i,
                    16
            );
            treadmills.add(treadmill);
        }

        System.out.println("\n=== BandaAlergare ===");

        for (Object element : treadmills){
            System.out.println(element);
        }

        // Bikes Array

        for (int i = 0; i < 10; i++){
            Bicicleta bike = new Bicicleta(
                    20 + i,
                    25.0 + i,
                    "Aluminium" + (i + 1),
                    "Disk" + (i + 1),
                    true,
                    "Mountain Bike " + (i + 1),
                    "Trek",
                    BigDecimal.valueOf(2500 + i * 100),
                    14.5 + i * 0.5,
                    12
            );
            bikes.add(bike);
        }

        System.out.println("\n=== Bicicleta ===");

        for (Object element : bikes){
            System.out.println(element);
        }

    }
}
