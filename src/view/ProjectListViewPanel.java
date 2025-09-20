package view;

import controller.ProjectController;
import model.Category;
import model.Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProjectListViewPanel extends JPanel {
    private final ProjectController projectCtrl = new ProjectController();
    private JTextField txtSearch;
    private JComboBox<Category> cboCategory;
    private JComboBox<String> cboSort;
    private JTable table;

    public interface DetailOpener { void openDetails(String projectId); }
    private final DetailOpener opener;

    public ProjectListViewPanel(DetailOpener opener) {
        this.opener = opener;
        setLayout(new BorderLayout(10,10));

        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSearch = new JTextField(16);
        cboCategory = new JComboBox<>(Category.values());
        cboCategory.insertItemAt(null, 0);
        cboCategory.setSelectedIndex(0);
        cboSort = new JComboBox<>(new String[]{"", "NEWEST", "ENDING_SOON", "TOP_FUNDED"});
        JButton btnApply = new JButton("Apply");
        JButton btnRefresh = new JButton("Refresh");
        north.add(new JLabel("Keyword:")); north.add(txtSearch);
        north.add(new JLabel("Category:")); north.add(cboCategory);
        north.add(new JLabel("Sort:")); north.add(cboSort);
        north.add(btnApply); north.add(btnRefresh);
        add(north, BorderLayout.NORTH);

        table = new JTable();
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOpen = new JButton("Open Details");
        south.add(btnOpen);
        add(south, BorderLayout.SOUTH);

        btnApply.addActionListener(e -> reload());
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); cboCategory.setSelectedIndex(0); cboSort.setSelectedIndex(0); reload(); });
        btnOpen.addActionListener(e -> openSelected());

        table.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() >= 0) openSelected();
            }
        });

        reload();
    }

    private void openSelected() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String id = (String) table.getValueAt(row, 0);
            opener.openDetails(id);
        } else {
            JOptionPane.showMessageDialog(this, "Select a project first.");
        }
    }

    private void reload() {
        String kw = txtSearch.getText().trim();
        Category cat = (Category) cboCategory.getSelectedItem();
        String sort = (String) cboSort.getSelectedItem();
        List<Project> list = projectCtrl.searchFilterSort(kw.isEmpty() ? null : kw, cat, (sort==null||sort.isEmpty())?null:sort);

        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Name","Category","Raised","Target","Deadline"}, 0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        for (Project p : list) {
            model.addRow(new Object[]{p.id, p.name, p.category, (long)p.currentRaised, (long)p.targetAmount, p.deadline});
        }
        table.setModel(model);
        table.setAutoCreateRowSorter(true);
        if (table.getRowCount() > 0) table.setRowSelectionInterval(0,0);
    }
}
