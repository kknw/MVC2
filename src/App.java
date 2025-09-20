import controller.AuthController;
import model.User;
import repository.UserRepository;
import view.ProjectDetailViewPanel;
import view.ProjectListViewPanel;
import view.StatsViewPanel;

import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().start());
    }

    private final AuthController auth = new AuthController();

    private void start() {
        // Ensure users file is available
        UserRepository ur = new UserRepository();
        if (ur.countUsers() == 0) {
            JOptionPane.showMessageDialog(null,
                "No users loaded.\nMake sure data/users.csv exists and contains lines like:\n\nalice,1234",
                "Users not found", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Simple login loop
        while (true) {
            JPanel panel = new JPanel(new GridLayout(0,1));
            JTextField user = new JTextField();
            JPasswordField pass = new JPasswordField();
            panel.add(new JLabel("Username:")); panel.add(user);
            panel.add(new JLabel("Password:")); panel.add(pass);

            int res = JOptionPane.showConfirmDialog(null, panel, "Login",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (res != JOptionPane.OK_OPTION) System.exit(0);

            if (auth.login(user.getText(), new String(pass.getPassword()))) break;
            JOptionPane.showMessageDialog(null, "Login failed: " + auth.getLastError());
        }

        User current = auth.getCurrentUser();

        JFrame f = new JFrame("CS Camp Computer Science Camp Crowdfunding (MVC / CSV) - Logged in as " + current.username);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(980, 620);
        f.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        ProjectDetailViewPanel detailPanel = new ProjectDetailViewPanel(current);
        ProjectListViewPanel listPanel = new ProjectListViewPanel(projectId -> {
            detailPanel.setProjectIdAndLoad(projectId);
            tabs.setSelectedIndex(1);
        });
        StatsViewPanel statsPanel = new StatsViewPanel();

        tabs.addTab("Project List", listPanel);
        tabs.addTab("Project Details", detailPanel);
        tabs.addTab("Statistics", statsPanel);

        f.setContentPane(tabs);
        f.setVisible(true);
    }
}
