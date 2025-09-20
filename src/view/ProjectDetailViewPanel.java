package view;

import controller.PledgeController;
import controller.ProjectController;
import model.Project;
import model.RewardTier;
import model.PledgeStatus;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProjectDetailViewPanel extends JPanel {
    private final ProjectController projectCtrl = new ProjectController();
    private final PledgeController pledgeCtrl = new PledgeController();

    private JTextField txtId, txtAmount, txtTier;
    private JLabel lblName, lblCategory, lblTarget, lblRaised, lblDeadline;
    private JProgressBar progressBar;
    private JTable tblTiers;

    private final User currentUser;

    public ProjectDetailViewPanel(User currentUser) {
        this.currentUser = currentUser;
        setLayout(new BorderLayout(10,10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtId = new JTextField(10);
        JButton btnLoad = new JButton("Load");
        top.add(new JLabel("Project ID:")); top.add(txtId); top.add(btnLoad);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(4,4,4,4); gc.anchor = GridBagConstraints.WEST;

        lblName = new JLabel("-");
        lblCategory = new JLabel("-");
        lblTarget = new JLabel("-");
        lblRaised = new JLabel("-");
        lblDeadline = new JLabel("-");
        progressBar = new JProgressBar(0,100);
        progressBar.setStringPainted(true);

        int r=0;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Name:"),gc);
        gc.gridx=1; center.add(lblName,gc); r++;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Category:"),gc);
        gc.gridx=1; center.add(lblCategory,gc); r++;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Target:"),gc);
        gc.gridx=1; center.add(lblTarget,gc); r++;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Raised:"),gc);
        gc.gridx=1; center.add(lblRaised,gc); r++;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Deadline:"),gc);
        gc.gridx=1; center.add(lblDeadline,gc); r++;
        gc.gridx=0; gc.gridy=r; center.add(new JLabel("Progress:"),gc);
        gc.gridx=1; gc.fill=GridBagConstraints.HORIZONTAL; gc.weightx=1; center.add(progressBar,gc);
        add(center, BorderLayout.CENTER);

        tblTiers = new JTable();
        add(new JScrollPane(tblTiers), BorderLayout.EAST);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtAmount = new JTextField(8);
        txtTier = new JTextField(12);
        JButton btnPledge = new JButton("Pledge");
        bottom.add(new JLabel("Amount:")); bottom.add(txtAmount);
        bottom.add(new JLabel("Tier (exact name or empty):")); bottom.add(txtTier);
        bottom.add(btnPledge);
        add(bottom, BorderLayout.SOUTH);

        btnLoad.addActionListener(e -> loadProject());
        btnPledge.addActionListener(e -> doPledge());
    }

    /** Let Project List prefill and load this page */
    public void setProjectIdAndLoad(String id) {
        txtId.setText(id);
        loadProject();
    }

    private void loadProject() {
        String id = txtId.getText().trim();
        Project p = projectCtrl.findById(id);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Project not found.");
            return;
        }
        lblName.setText(p.name);
        lblCategory.setText(p.category.toString());
        lblTarget.setText(String.format("%.0f", p.targetAmount));
        lblRaised.setText(String.format("%.0f", p.currentRaised));
        lblDeadline.setText(p.deadline.toString());

        int percent = (int)Math.round((p.currentRaised / p.targetAmount) * 100.0);
        percent = Math.max(0, Math.min(100, percent));
        progressBar.setValue(percent);
        progressBar.setString(percent + "%");

        List<RewardTier> tiers = projectCtrl.tiersOf(p.id);
        DefaultTableModel m = new DefaultTableModel(new Object[]{"Tier","Minimum","Remaining"},0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        for (RewardTier t : tiers) m.addRow(new Object[]{t.tierName, (long)t.minAmount, t.quota});
        tblTiers.setModel(m);
    }

    private void doPledge() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this, "Load a project first."); return; }
        double amount;
        try { amount = Double.parseDouble(txtAmount.getText().trim()); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this, "Invalid amount."); return; }
        if (amount <= 0) { JOptionPane.showMessageDialog(this, "Amount must be > 0."); return; }
        String tier = txtTier.getText().trim();

        PledgeStatus status = pledgeCtrl.createPledge(currentUser, id, amount, tier);
        JOptionPane.showMessageDialog(this, "Pledge result: " + status);
        loadProject();
    }
}
