package jocuri_curte;

import model.EchipamentSportiv;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class EquipmentFilters {

    private EquipmentFilters() {
    }

    /** Matches items whose price is within [minPrice, maxPrice]. */
    public static List<EchipamentSportiv> filterByPriceRange(List<?> items,
                                                             BigDecimal minPrice,
                                                             BigDecimal maxPrice) {
        List<EchipamentSportiv> result = new ArrayList<>();

        for (Object item : items) {
            if (item instanceof EchipamentSportiv equipment && equipment.getPrice() != null) {
                BigDecimal price = equipment.getPrice();
                if (price.compareTo(minPrice) >= 0 && price.compareTo(maxPrice) <= 0) {
                    result.add(equipment);
                }
            }
        }
        return result;
    }

    /** Matches items of the given brand (case-insensitive) usable at the given age. */
    public static List<EchipamentSportiv> filterByBrandAndAge(List<?> items,
                                                              String brand,
                                                              int userAge) {
        List<EchipamentSportiv> result = new ArrayList<>();

        for (Object item : items) {
            if (item instanceof EchipamentSportiv equipment
                    && equipment.getBrand() != null
                    && equipment.getBrand().equalsIgnoreCase(brand)
                    && equipment.getMinimumUserAge() <= userAge) {
                result.add(equipment);
            }
        }
        return result;
    }
}