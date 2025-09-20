package view;

import controller.StatsController;

import javax.swing.*;
import java.awt.*;

public class StatsViewPanel extends JPanel {
    private final StatsController statsCtrl = new StatsController();
    private JLabel lblSuccess = new JLabel("0");
    private JLabel lblRejected = new JLabel("0");

    public StatsViewPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(10,10,10,10);
        gc.anchor = GridBagConstraints.WEST;

        gc.gridx=0; gc.gridy=0; add(new JLabel("Successful pledges:"), gc);
        gc.gridx=1; add(lblSuccess, gc);
        gc.gridx=0; gc.gridy=1; add(new JLabel("Rejected pledges:"), gc);
        gc.gridx=1; add(lblRejected, gc);

        JButton btnRefresh = new JButton("Refresh");
        gc.gridx=0; gc.gridy=2; gc.gridwidth=2;
        add(btnRefresh, gc);

        btnRefresh.addActionListener(e -> refresh());
        refresh();
    }

    private void refresh() {
        lblSuccess.setText(Long.toString(statsCtrl.countSuccess()));
        lblRejected.setText(Long.toString(statsCtrl.countRejected()));
    }
}
