package ilusha.UI.TableModels;

import ilusha.Role;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.List;

public class RoleTableModel extends AbstractTableModel {
    private final List<Role> data;

    public RoleTableModel(List<Role> data) {
        this.data = data;
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return Role.FieldsToString.length; }
    @Override public String getColumnName(int col) { return Role.FieldsToString[col]; }

    @Override
    public Class<?> getColumnClass(int col) {
        return switch (col) {
            case 2 -> BigDecimal.class;
            case 3, 5, 7 -> Double.class;
            case 4, 6 -> Integer.class;
            case 9 -> Boolean.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int row, int col) {
        Role r = data.get(row);
        return switch (col) {
            case 0 -> r.getName();
            case 1 -> r.getBrand();
            case 2 -> r.getPrice();
            case 3 -> r.getWeightKg();
            case 4 -> r.getMinimumUserAge();
            case 5 -> r.getBootSize();
            case 6 -> r.getWheelsPerSkate();
            case 7 -> r.getWheelDiameterMm();
            case 8 -> r.getBearingRating();
            case 9 -> r.isHasHeelBrake(); // schimbă în r.getHasHeelBrake() dacă așa e numit getter-ul
            default -> null;
        };
    }
}
