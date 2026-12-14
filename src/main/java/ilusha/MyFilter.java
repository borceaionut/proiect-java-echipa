package ilusha;

import ilusha.UI.FilterRow;
import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MyFilter {

    public static final Double[] DEFAULT_LIMIT_RANGE = {0.0, 999.99};

    public static Double[] readRange (FilterRow row) {
        String minText = row.getMinField().getText().trim();
        String maxText = row.getMaxField().getText().trim();

        if (minText.isEmpty() && maxText.isEmpty()) {
            return null; // Skip this criterion
        }

        double min = minText.isEmpty() ? 0.0 : Double.parseDouble(minText);
        double max = maxText.isEmpty() ? Double.POSITIVE_INFINITY : Double.parseDouble(maxText);

        if (min > max) {
            double temp = min;
            min = max;
            max = temp;
        }

        return new Double[]{min, max};
    }

    // Filter Echipament Sportiv
    public static void filterEchipamentSportiv(List<? extends EchipamentSportiv> list, Double[] priceLimit, Double[] weightLimit) {
        if (priceLimit == null && weightLimit == null) {
            return;
        }

        list.removeIf(equipment -> {
            boolean priceMatches = priceLimit == null ||
                    (equipment.getPrice().compareTo(BigDecimal.valueOf(priceLimit[0])) >= 0)
                            && equipment.getPrice().compareTo(BigDecimal.valueOf(priceLimit[1])) <= 0;
            boolean weightMatches = weightLimit == null ||
                    (equipment.getWeightKg() >= weightLimit[0] && equipment.getWeightKg() <= weightLimit[1]);

            return !(priceMatches && weightMatches); // Remove if it fails either check
        });

    }

    // Filter Patine Gheata
    public static void filterPatineGheata(List<PatineGheata> patineGheataList, Double[] priceLimit, Double[] weightLimit,
                                          String skateType, String bladeMaterial, Boolean insulated) {
        filterEchipamentSportiv(patineGheataList, priceLimit, weightLimit);

        patineGheataList.removeIf(patineGheata -> {
            boolean bladeMaterialMatches = bladeMaterial == null || bladeMaterial.isBlank()
                    || (patineGheata.getBladeMaterial() != null
                    && patineGheata.getBladeMaterial().equalsIgnoreCase(bladeMaterial.trim()));

            boolean skateTypeMatches = skateType == null || skateType.isBlank()
                    || (patineGheata.getSkateType() != null
                    && patineGheata.getSkateType().equalsIgnoreCase(skateType.trim()));

            boolean insulatedMatches = insulated == null || patineGheata.isInsulated() == insulated;

            return !(bladeMaterialMatches && skateTypeMatches && insulatedMatches);
        });
    }

    // Filter Role
    public static void filterRole(List<Role> roleList, Double[] priceLimit, Double[] weightLimit,
                                  Double[] bootSizeLimit, Integer wheelsPerSkate) {
        filterEchipamentSportiv(roleList, priceLimit, weightLimit);

        roleList.removeIf(role -> {
            boolean bootSizeMatches = bootSizeLimit == null ||
                    (role.getBootSize() >= bootSizeLimit[0] && role.getBootSize() <= bootSizeLimit[1]);
            boolean wheelsPerSkateMatches = wheelsPerSkate == null ||
                    role.getWheelsPerSkate() == wheelsPerSkate;

            return !(bootSizeMatches && wheelsPerSkateMatches);
        });
    }
}
