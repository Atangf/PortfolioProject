import components.scoreboard.Scoreboard;
import components.scoreboard.Scoreboard1;

/**
 * Use case 2: tallying votes for new motion.
 *
 * <p>
 * {@code home} counts "yes" votes and {@code guest} counts "no" votes.
 * {@code totalPoints} is the turnout, {@code margin} is how decisive the vote
 * was, and {@code isTied} detects wether a revote is needed.
 *
 * @author Atang Fontem
 */
public final class PollTrackerUseCase {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private PollTrackerUseCase() {
    }

    /**
     * Counts each ballot onto the scoreboard: {@code true} is a "yes" vote and
     * {@code false} is a "no" vote.
     *
     * @param ballots
     *            the ballots cast
     * @return a scoreboard holding the tally
     * @ensures tally = (number of true ballots, number of false ballots)
     */
    private static Scoreboard tally(boolean[] ballots) {
        Scoreboard votes = new Scoreboard1();
        for (boolean yes : ballots) {
            if (yes) {
                votes.addHome(1);
            } else {
                votes.addGuest(1);
            }
        }
        return votes;
    }

    /**
     * Reports the outcome of a vote.
     *
     * @param name
     *            the name of the law
     * @param ballots
     *            the ballots cast
     */
    private static void report(String name, boolean[] ballots) {
        Scoreboard votes = tally(ballots);

        System.out.println("Law: " + name);
        System.out.println("Tally (yes, no): " + votes);
        System.out.println("Turnout: " + votes.totalPoints());

        if (votes.isTied()) {
            System.out.println("Result: tied, a revote is required");
        } else if ("home".equals(votes.leader())) {
            System.out.println("Result: passes by " + votes.margin());
        } else {
            System.out.println("Result: fails by " + votes.margin());
        }
        System.out.println("");
    }

    /**
     * Runs the use case.
     *
     * @param args
     *            the command line arguments; unused
     */
    public static void main(String[] args) {
        boolean[] budget = { true, true, false, true, false, true, true };
        boolean[] bylaws = { true, false, false, true, false, true };

        report("Approve the new school budget", budget); // (5, 2), passes by 3
        report("Add a new law", bylaws); // (3, 3), tied
    }

}
