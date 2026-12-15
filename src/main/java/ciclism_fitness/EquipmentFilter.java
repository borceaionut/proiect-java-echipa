package ciclism_fitness;
import java.util.ArrayList;
import java.math.BigDecimal;

public class EquipmentFilter {

    /**
     * Returns bicycles with a gear count strictly greater
     * than the specified minimumGears.
     * Does not modify the original collection.
     */

    public static ArrayList<Bicicleta> filterByGearCount(ArrayList<Object> bikes, int minimumGears, BigDecimal price) {

        ArrayList<Bicicleta> result = new ArrayList<>();

        for (Object element : bikes) {
            if (element instanceof Bicicleta) {
                Bicicleta bike = (Bicicleta) element;
                if (bike.getGearCount() > minimumGears && bike.getPrice().compareTo(price) <= 0) {
                    result.add(bike);
                }
            }
        }
        return result;
    }

    /**
     * Returns treadmills with a maximum speed greater than
     * or equal to the specified minimumSpeed.
     * Does not modify the original collection.
     */

    public static ArrayList<BandaAlergare> filterByMaxSpeed(ArrayList<Object> treadmills, double minimumSpeed, BigDecimal price) {
        ArrayList<BandaAlergare> result = new ArrayList<>();

        for (Object element : treadmills) {
            if (element instanceof BandaAlergare) {
                BandaAlergare treadmill = (BandaAlergare) element;
                if (treadmill.getMaxSpeedKmh() >= minimumSpeed && treadmill.getPrice().compareTo(price) <= 0) {
                    result.add(treadmill);
                }
            }
        }
        return result;
    }
}
