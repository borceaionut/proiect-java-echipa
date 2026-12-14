package ilusha;

import model.ColumnSpec;
import model.EchipamentSportiv;
import model.FilterSpec;
import model.TypeOfFilter;

import java.math.BigDecimal;
import java.util.List;

public class Role extends EchipamentSportiv {

    private double bootSize;
    private int wheelsPerSkate;
    private double wheelDiameterMm;
    private String bearingRating;
    private boolean hasHeelBrake;
    public final static String CLASS_NAME = "Role";

    public static final FilterSpec BOOT_SIZE = new FilterSpec("Boot size", TypeOfFilter.DEFAULT);
    public static final FilterSpec WHEELS_PER_SKATE = new FilterSpec("Wheels per skate", TypeOfFilter.INTEGER);

    public static final List<FilterSpec> FILTERS = List.of(
            PRICE, WEIGHT, BOOT_SIZE, WHEELS_PER_SKATE
    );

    public static final List<ColumnSpec<Role>> COLUMNS = List.of(
            new ColumnSpec<>("Nume (ID)", String.class, Role::getName),
            new ColumnSpec<>("Brand", String.class, Role::getBrand),
            new ColumnSpec<>("Preț", Double.class, Role::getPrice),
            new ColumnSpec<>("Greutate (kg)", Double.class, Role::getWeightKg),
            new ColumnSpec<>("Vârstă min.", Integer.class, Role::getMinimumUserAge),
            new ColumnSpec<>("Mărime", Double.class, Role::getBootSize),
            new ColumnSpec<>("Nr. roți", Integer.class, Role::getWheelsPerSkate),
            new ColumnSpec<>("Diametru roți (mm)", Integer.class, Role::getWheelDiameterMm),
            new ColumnSpec<>("Rulmenți", String.class, Role::getBearingRating),
            new ColumnSpec<>("Frână călcâi", Boolean.class, Role::isHasHeelBrake)
    );


    public Role() {
        super();
    }

    public Role(String name, String brand, BigDecimal price, double weightKg, int minimumUserAge, double bootSize, int wheelsPerSkate, double wheelDiameterMm, String bearingRating, boolean hasHeelBrake) {
        super(name, brand, price, weightKg, minimumUserAge);
        this.bootSize = bootSize;
        this.wheelsPerSkate = wheelsPerSkate;
        this.wheelDiameterMm = wheelDiameterMm;
        this.bearingRating = bearingRating;
        this.hasHeelBrake = hasHeelBrake;
    }

    public Role(Role other) {
        super(other);
        bootSize = other.bootSize;
        wheelsPerSkate = other.wheelsPerSkate;
        wheelDiameterMm = other.wheelDiameterMm;
        bearingRating = other.bearingRating;
        hasHeelBrake = other.hasHeelBrake;
    }

    public double getBootSize() {
        return bootSize;
    }
    public int getWheelsPerSkate() {
        return wheelsPerSkate;
    }
    public double getWheelDiameterMm() {
        return wheelDiameterMm;
    }
    public String getBearingRating() {
        return bearingRating;
    }
    public boolean isHasHeelBrake() {
        return hasHeelBrake;
    }

    @Override
    public String getMaintenanceInstructions() {
        return "Clean the wheels and check that they are secure.";
    }

    @Override
    public String getUsageInstructions() {
        return "Wear a helmet and pads. Skate on smooth surfaces.";
    }

    @Override
    public String toString() {
        return super.toString() + "\nRole{" +
                "bootSizeEu=" + bootSize +
                ", wheelsPerSkate=" + wheelsPerSkate +
                ", wheelDiameterMm=" + wheelDiameterMm +
                ", bearingRating='" + bearingRating + '\'' +
                ", hasHeelBrake=" + hasHeelBrake +
                '}';
    }
}
