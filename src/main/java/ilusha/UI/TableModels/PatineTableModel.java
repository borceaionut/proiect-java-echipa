package ilusha.UI.TableModels;

import ilusha.PatineGheata;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.List;

public class PatineTableModel extends AbstractTableModel {

    private final List<PatineGheata> data;

    public PatineTableModel(List<PatineGheata> data) {
        this.data = data;
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return PatineGheata.FieldsToString.length; }
    @Override public String getColumnName(int col) { return PatineGheata.FieldsToString[col]; }

    @Override
    public Class<?> getColumnClass(int col) {
        return switch (col) {
            case 2 -> BigDecimal.class;
            case 3, 5, 8 -> Double.class;
            case 4 -> Integer.class;
            case 9 -> Boolean.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int row, int col) {
        PatineGheata p = data.get(row);
        return switch (col) {
            case 0 -> p.getName();
            case 1 -> p.getBrand();
            case 2 -> p.getPrice();
            case 3 -> p.getWeightKg();
            case 4 -> p.getMinimumUserAge();
            case 5 -> p.getBootSizeEu();
            case 6 -> p.getSkateType();
            case 7 -> p.getBladeMaterial();
            case 8 -> p.getBladeLengthCm();
            case 9 -> p.isInsulated();
            default -> null;
        };
    }
}