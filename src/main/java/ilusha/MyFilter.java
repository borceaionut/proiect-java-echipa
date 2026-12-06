package ilusha;

import ilusha.UI.FilterRow;
import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MyFilter {

    public static final Double[] DEFAULT_LIMIT_RANGE = {0.0, 999.99};
    public static final List<String> boolFiltersList = Arrays.asList(PatineGheata.FILTER_LIST.get(2));
    public static final List<String> integerFiltersList = Arrays.asList(Role.FILTER_LIST.get(3));
    public static final List<String> stringFiltersList = Arrays.asList(Role.FILTER_LIST.get(2), Role.FILTER_LIST.get(3));

    static Double[] readRange(Scanner sc) {
        String input = sc.nextLine().trim();

        if (input.isBlank()) {
            return DEFAULT_LIMIT_RANGE;
        }

        String[] intervals = input.split("-");
        if (intervals.length != 2 || intervals[0].isBlank() || intervals[1].isBlank()) {
            System.out.println("Invalid range. Using default range.");
            return DEFAULT_LIMIT_RANGE;
        }

        return new Double[]{Double.parseDouble(intervals[0].trim()), Double.parseDouble(intervals[1].trim())};
    }

    public static Double[] readRange (FilterRow row) {
        String minText = row.getMinField().getText().trim();
        String maxText = row.getMaxField().getText().trim();

        if (minText.isEmpty() && maxText.isEmpty()) {
            return null; // Let MyFilter skip this criterion
        }

        double min = Double.parseDouble(minText);
        double max = Double.parseDouble(maxText);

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

        for (EchipamentSportiv equipment : list) {
            boolean priceMatches = true;
            boolean weightMatches = true;

            if (priceLimit != null) {
                priceMatches = equipment.getPrice().compareTo(BigDecimal.valueOf(priceLimit[0])) >= 0
                        && equipment.getPrice().compareTo(BigDecimal.valueOf(priceLimit[1])) <= 0;
            }
            if (weightLimit != null) {
                weightMatches = equipment.getWeightKg() >= weightLimit[0] && equipment.getWeightKg() <= weightLimit[1];
            }

            if (priceMatches && weightMatches) {
                list.remove(equipment);
            }
        }
    }

    // Filter Patine Gheata
    public static void filterPatineGheata(List<PatineGheata> patineGheataList, Double[] priceLimit, Double[] weightLimit,
                                          String skateType, String bladeMaterial, Boolean insulated) {
        filterEchipamentSportiv(patineGheataList, priceLimit, weightLimit);
        for (PatineGheata patineGheata : patineGheataList) {

            boolean bladeMaterialMatches = bladeMaterial == null || bladeMaterial.equalsIgnoreCase(patineGheata.getBladeMaterial());
            boolean insulatedMatches = insulated == null || patineGheata.isInsulated() == insulated;
            boolean skateTypeMatches = skateType.isBlank()
                    || (patineGheata.getSkateType() != null
                    && patineGheata.getSkateType().equalsIgnoreCase(skateType.trim()));

            if (insulatedMatches && skateTypeMatches && bladeMaterialMatches) {
                System.out.println(patineGheata);
            }
        }
    }

    // Filter Role
    public static void filterRole(List<Role> roleList, Double[] priceLimit, Double[] weightLimit,
                                  Double[] bootSizeLimit, Integer wheelsPerSkate) {
        filterEchipamentSportiv(roleList, priceLimit, weightLimit);
        for (Role role : roleList) {
            boolean bootSizeMatches = true;
            if (bootSizeLimit != null) {
                bootSizeMatches = role.getBootSize() >= bootSizeLimit[0] && role.getBootSize() <= bootSizeLimit[1];
            }
            boolean wheelsPerSkateMatches = wheelsPerSkate == null || role.getWheelsPerSkate() == wheelsPerSkate;

            if (!bootSizeMatches && !wheelsPerSkateMatches) {
                roleList.remove(role);
            }
        }
    }
}
