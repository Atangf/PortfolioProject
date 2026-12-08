import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import components.scoreboard.Scoreboard;
import components.scoreboard.Scoreboard1;

/**
 * Use case 1: a simple physical style basketball scoreboard.
 *
 * <p>
 * Shows the words HOME and GUEST with the scores underneath in boxes, plus
 * "Add Home", "Add Guest", and "Clear Board" buttons. All score keeping is done
 * by the {@code Scoreboard} component; the window only displays it and calls
 * its methods when a button is pressed.
 *
 * @author Atang Fontem
 */
public final class BasketballGameUseCase {

    /**
     * Points added when an add button is pressed.
     */
    private static final int POINTS_PER_PRESS = 1;

    /**
     * Font size for the team names.
     */
    private static final int NAME_SIZE = 28;

    /**
     * Font size for the scores.
     */
    private static final int SCORE_SIZE = 72;

    /**
     * Width of the window in pixels.
     */
    private static final int WIDTH = 520;

    /**
     * Height of the window in pixels.
     */
    private static final int HEIGHT = 300;

    /**
     * Border thickness around each score box.
     */
    private static final int BORDER = 4;

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private BasketballGameUseCase() {
    }

    /**
     * Creates a label for a team name.
     *
     * @param text
     *            the name to show
     * @return the label
     */
    private static JLabel nameLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, NAME_SIZE));
        return label;
    }

    /**
     * Creates a label that looks like a score box.
     *
     * @return the label
     */
    private static JLabel scoreBox() {
        JLabel box = new JLabel("0", SwingConstants.CENTER);
        box.setFont(new Font(Font.MONOSPACED, Font.BOLD, SCORE_SIZE));
        box.setOpaque(true);
        box.setBackground(Color.BLACK);
        box.setForeground(Color.RED);
        box.setBorder(BorderFactory.createLineBorder(Color.GRAY, BORDER));
        return box;
    }

    /**
     * Builds and shows the scoreboard window.
     */
    private static void createAndShow() {
        Scoreboard board = new Scoreboard1();

        JLabel homeBox = scoreBox();
        JLabel guestBox = scoreBox();

        JPanel display = new JPanel(new GridLayout(2, 2, BORDER, BORDER));
        display.setBorder(BorderFactory.createEmptyBorder(BORDER * 2,
                BORDER * 2, BORDER * 2, BORDER * 2));
        display.add(nameLabel("HOME"));
        display.add(nameLabel("GUEST"));
        display.add(homeBox);
        display.add(guestBox);

        JButton addHome = new JButton("Add Home");
        JButton addGuest = new JButton("Add Guest");
        JButton clear = new JButton("Clear Board");

        JPanel buttons = new JPanel();
        buttons.add(addHome);
        buttons.add(addGuest);
        buttons.add(clear);

        addHome.addActionListener(e -> {
            board.addHome(POINTS_PER_PRESS);
            homeBox.setText(Integer.toString(board.homeScore()));
        });
        addGuest.addActionListener(e -> {
            board.addGuest(POINTS_PER_PRESS);
            guestBox.setText(Integer.toString(board.guestScore()));
        });
        clear.addActionListener(e -> {
            board.clear();
            homeBox.setText(Integer.toString(board.homeScore()));
            guestBox.setText(Integer.toString(board.guestScore()));
        });

        JFrame frame = new JFrame("Scoreboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(display, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Runs the use case.
     *
     * @param args
     *            the command line arguments; unused
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BasketballGameUseCase::createAndShow);
    }
}
