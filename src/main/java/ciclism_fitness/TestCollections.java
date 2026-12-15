
package ciclism_fitness;

import model.EchipamentSportiv;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class TestCollections {
    public static void main(String[] args) {

        ArrayList<Object> equipments = new ArrayList<>();
        ArrayList<Object> treadmills = new ArrayList<>();
        ArrayList<Object> bikes = new ArrayList<>();

        // Creating scanner
        Scanner scanner = new Scanner(System.in);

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
                    14.5 + i,
                    12
            );
            bikes.add(bike);
        }

        System.out.println("\n=== Bicicleta ===");

        for (int i = 0; i < bikes.size(); i += 2) {
            System.out.println(bikes.get(i));
        }

        // Filtrating Arrays
        System.out.println("\n=== Filtered Arrays ===");
        System.out.print("Enter minimum gear count and price: ");
        int minimumGears = scanner.nextInt();
        BigDecimal maxBikePrice = scanner.nextBigDecimal();

        ArrayList<Bicicleta> filteredBikes = EquipmentFilter.filterByGearCount(bikes, minimumGears, maxBikePrice);


        System.out.print("Enter minimum speed and price: ");
        double minimumSpeed = scanner.nextDouble();
        BigDecimal maxTreadmillPrice = scanner.nextBigDecimal();
        ArrayList<BandaAlergare> filteredTreadmills = EquipmentFilter.filterByMaxSpeed(treadmills, minimumSpeed, maxTreadmillPrice);


        if(filteredBikes.isEmpty()){
            System.out.println("No matching bicycles found.");
        } else {
            for (Bicicleta bike : filteredBikes){
                System.out.println(bike);
            }
        }

        if(filteredTreadmills.isEmpty()){
            System.out.println("No matching treadmills found.");
        } else {
            for (BandaAlergare treadmill : filteredTreadmills){
                System.out.println(treadmill);
            }
        }

        scanner.close();

    }
}
