package ilusha;

import model.ColumnSpec;
import model.EchipamentSportiv;
import model.FilterSpec;
import model.TypeOfFilter;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class PatineGheata extends EchipamentSportiv {

    public final static String CLASS_NAME = "PatineGheata";

    public static final FilterSpec SKATE_TYPE = new FilterSpec("Skate type", TypeOfFilter.STRING);
    public static final FilterSpec BLADE_MATERIAL = new FilterSpec("Blade material", TypeOfFilter.STRING);
    public static final FilterSpec INSULATED = new FilterSpec("Insulated", TypeOfFilter.BOOL);

    public static final List<FilterSpec> FILTERS = List.of(
            PRICE, WEIGHT, SKATE_TYPE, BLADE_MATERIAL, INSULATED
    );

    public static final List<ColumnSpec<PatineGheata>> COLUMNS = List.of(
            new ColumnSpec<>("Nume (ID)", String.class, PatineGheata::getName),
            new ColumnSpec<>("Brand", String.class, PatineGheata::getBrand),
            new ColumnSpec<>("Preț", Double.class, PatineGheata::getPrice),
            new ColumnSpec<>("Greutate (kg)", Double.class, PatineGheata::getWeightKg),
            new ColumnSpec<>("Vârstă min.", Integer.class, PatineGheata::getMinimumUserAge),
            new ColumnSpec<>("Tip patine", String.class, PatineGheata::getSkateType),
            new ColumnSpec<>("Material lamă", String.class, PatineGheata::getBladeMaterial),
            new ColumnSpec<>("Izolate termic", Boolean.class, PatineGheata::isInsulated)
            // Add any remaining PatineGheata columns here
    );

    private double bootSizeEu;
    private String skateType;
    private String bladeMaterial;
    private double bladeLengthCm;
    private boolean insulated;

    public PatineGheata() {
        super();
    }

    public PatineGheata(PatineGheata other) {
        super(other);
        this.bootSizeEu = other.bootSizeEu;
        this.skateType = other.skateType;
        this.bladeMaterial = other.bladeMaterial;
        this.bladeLengthCm = other.bladeLengthCm;
        this.insulated = other.insulated;
    }

    public PatineGheata(String name, String brand, BigDecimal price, double weightKg, int minimumUserAge, double bootSizeEu, String skateType, String bladeMaterial, double bladeLengthCm, boolean insulated) {
        super(name, brand, price, weightKg, minimumUserAge);
        this.bootSizeEu = bootSizeEu;
        this.skateType = skateType;
        this.bladeMaterial = bladeMaterial;
        this.bladeLengthCm = bladeLengthCm;
        this.insulated = insulated;
    }

    public double getBootSizeEu() {
        return bootSizeEu;
    }

    public String getSkateType() {
        return skateType;
    }

    public String getBladeMaterial() {
        return bladeMaterial;
    }

    public double getBladeLengthCm() {
        return bladeLengthCm;
    }

    public boolean isInsulated() {
        return insulated;
    }

    @Override
    public String getMaintenanceInstructions() {
        return "Dry the blades after each use and sharpen them as needed.";
    }

    @Override
    public String getUsageInstructions() {
        return "Tie the laces securely and skate only on ice.";
    }

    @Override
    public String toString() {
        return super.toString() + "\nPatineGheata{" +
                "bootSizeEu=" + bootSizeEu +
                ", skateType='" + skateType + '\'' +
                ", bladeMaterial='" + bladeMaterial + '\'' +
                ", bladeLengthCm=" + bladeLengthCm +
                ", insulated=" + insulated +
                '}';
    }
}
