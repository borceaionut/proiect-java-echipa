package ilusha;

import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class Role extends EchipamentSportiv {

    private double bootSize;
    private int wheelsPerSkate;
    private double wheelDiameterMm;
    private String bearingRating;
    private boolean hasHeelBrake;

    public static final List<String> FILTER_LIST = Arrays.asList(
            "Price range",
            "Weight (kg)",
            "Boot size (EU)",
            "Wheels per skate"
    );
    public final static String CLASS_NAME = "Role";
    public static final String[] FieldsToString = {
            "Nume (ID)", "Brand", "Preț", "Greutate (kg)", "Vârstă min.",
            "Mărime gheată", "Nr. roți", "Diametru roți (mm)", "Rulmenți", "Frână călcâi"
    };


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

    public void setBootSize(double bootSize) {
        this.bootSize = bootSize;
    }

    public int getWheelsPerSkate() {
        return wheelsPerSkate;
    }

    public void setWheelsPerSkate(int wheelsPerSkate) {
        this.wheelsPerSkate = wheelsPerSkate;
    }

    public double getWheelDiameterMm() {
        return wheelDiameterMm;
    }

    public void setWheelDiameterMm(double wheelDiameterMm) {
        this.wheelDiameterMm = wheelDiameterMm;
    }

    public String getBearingRating() {
        return bearingRating;
    }

    public void setBearingRating(String bearingRating) {
        this.bearingRating = bearingRating;
    }

    public boolean isHasHeelBrake() {
        return hasHeelBrake;
    }

    public void setHasHeelBrake(boolean hasHeelBrake) {
        this.hasHeelBrake = hasHeelBrake;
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
