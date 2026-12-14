package ilusha.UI;

import model.ColumnSpec;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class EquipmentTableModel<T> extends AbstractTableModel {
    private final List<T> data;
    private final List<ColumnSpec<T>> columns;

    public EquipmentTableModel(List<T> data, List<ColumnSpec<T>> columns) {
        this.data = data;
        this.columns = columns;
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return columns.size(); }
    @Override public String getColumnName(int col) { return columns.get(col).header(); }
    @Override public Class<?> getColumnClass(int col) { return columns.get(col).columnClass(); }

    @Override
    public Object getValueAt(int row, int col) {
        return columns.get(col).extractor().apply(data.get(row));
    }
}