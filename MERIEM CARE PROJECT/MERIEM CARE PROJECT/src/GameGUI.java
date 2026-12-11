import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/**
 * A lightweight Swing interface providing a graphical front-end
 * for interacting with the Tournament system. Designed primarily
 * as a simple dashboard for exploring core functionality.
 */
public class GameGUI extends JFrame {

    private final Tournament tournament;
    private final JTextArea outputArea;

    public GameGUI(String vizierName) {
        super("Champions of the Realm — GUI Edition");
        this.tournament = new Tournament(vizierName);
        this.outputArea = new JTextArea();
        initialise();
    }

    /**
     * Configures window layout, menus, and bottom action panel.
     */
    private void initialise() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(700, 500));
        setLayout(new BorderLayout());

        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        setJMenuBar(buildMenuBar());
        add(buildFooterPanel(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Constructs the main menu bar with champion & challenge options.
     */
    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        // Champion menu
        JMenu championMenu = new JMenu("Champions");
        championMenu.add(makeMenuItem("Show Active Team", e -> outputArea.setText(tournament.viewTeam())));
        championMenu.add(makeMenuItem("Show Reserves", e -> outputArea.setText(tournament.viewAvailableChampions())));
        championMenu.add(makeMenuItem("Inspect Champion", e -> handleViewChampion()));
        championMenu.add(makeMenuItem("Recruit Champion", e -> handleRecruitChampion()));
        bar.add(championMenu);

        // Challenge menu
        JMenu challengeMenu = new JMenu("Challenges");
        challengeMenu.add(makeMenuItem("List All Challenges", e -> outputArea.setText(tournament.viewChallenges())));
        challengeMenu.add(makeMenuItem("Challenge Info", e -> handleViewChallenge()));
        challengeMenu.add(makeMenuItem("Attempt a Challenge", e -> handleAttemptChallenge()));
        bar.add(challengeMenu);

        return bar;
    }

    /**
     * Creates a footer with quick action buttons.
     */
    private JPanel buildFooterPanel() {
        JPanel panel = new JPanel();

        JButton stateBtn = new JButton("Show Summary");
        stateBtn.addActionListener(this::handleViewState);

        JButton clearBtn = new JButton("Clear View");
        clearBtn.addActionListener(e -> outputArea.setText(""));

        panel.add(stateBtn);
        panel.add(clearBtn);
        return panel;
    }

    private JMenuItem makeMenuItem(String label, java.awt.event.ActionListener listener) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(listener);
        return item;
    }

    // -------------------------------------------------------------------------
    // Champion-related actions
    // -------------------------------------------------------------------------

    private void handleViewChampion() {
        String name = JOptionPane.showInputDialog(this, "Enter champion name to inspect:");
        if (name != null && !name.isBlank()) {
            outputArea.setText(tournament.getChampionDetails(name));
        }
    }

    private void handleRecruitChampion() {
        String name = JOptionPane.showInputDialog(this, "Enter champion name to recruit:");
        if (name != null && !name.isBlank()) {
            boolean ok = tournament.enterChampion(name);
            JOptionPane.showMessageDialog(
                    this,
                    ok ? "Recruitment successful!" : "Recruitment failed. Check treasury or name.",
                    "Recruit Champion",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // -------------------------------------------------------------------------
    // Challenge-related actions
    // -------------------------------------------------------------------------

    private void handleViewChallenge() {
        String input = JOptionPane.showInputDialog(this, "Enter challenge number:");
        try {
            int n = Integer.parseInt(input);
            outputArea.setText(tournament.getChallengeDetails(n));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid number entered.");
        }
    }

    private void handleAttemptChallenge() {
        String input = JOptionPane.showInputDialog(this, "Attempt which challenge number?");
        try {
            int n = Integer.parseInt(input);
            int result = tournament.meetChallenge(n);

            String message;
            switch (result) {
                case 0 -> message = "Success! Treasury now: " + tournament.getTreasury();
                case 1 -> message = "Challenge failed. Treasury now: " + tournament.getTreasury();
                case 2 -> message = "No eligible champion available for this task.";
                case 3 -> message = "Disaster! Treasury depleted and no remaining champions.";
                default -> message = "Unknown challenge.";
            }

            JOptionPane.showMessageDialog(this, message);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid challenge number.");
        }
    }

    // -------------------------------------------------------------------------
    // Summary view
    // -------------------------------------------------------------------------

    private void handleViewState(ActionEvent e) {
        StringBuilder sb = new StringBuilder();
        sb.append("Treasury: ").append(tournament.getTreasury()).append("\n\n");
        sb.append("=== Active Team ===\n");
        sb.append(tournament.viewTeam()).append("\n\n");
        sb.append("=== Reserve Champions ===\n");
        sb.append(tournament.viewAvailableChampions());

        outputArea.setText(sb.toString());
    }

    // -------------------------------------------------------------------------
    // GUI launcher
    // -------------------------------------------------------------------------

    public static void launch(String vizierName) {
        SwingUtilities.invokeLater(() -> new GameGUI(vizierName).setVisible(true));
    }
}
