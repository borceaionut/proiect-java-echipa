package ilusha.UI.TableModels;


import model.EchipamentSportiv;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.List;

public class EchipamentTableModel extends AbstractTableModel {

    private final List<EchipamentSportiv> data;

    public EchipamentTableModel(List<EchipamentSportiv> data) {
        this.data = data;
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return EchipamentSportiv.FieldsToString.size(); }
    @Override public String getColumnName(int col) { return EchipamentSportiv.FieldsToString.get(col); }

    @Override
    public Class<?> getColumnClass(int col) {
        return switch (col) {
            case 2 -> BigDecimal.class;
            case 3 -> Double.class;
            case 4 -> Integer.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int row, int col) {
        EchipamentSportiv p = data.get(row);
        return switch (col) {
            case 0 -> p.getName();
            case 1 -> p.getBrand();
            case 2 -> p.getPrice();
            case 3 -> p.getWeightKg();
            case 4 -> p.getMinimumUserAge();
            default -> null;
        };
    }
}
