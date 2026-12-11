import java.util.Scanner;

/**
 * A lightweight console-based interface for interacting with the
 * Tournament system. Intended for demonstration and manual testing.
 */
public class GameUI {

    private final Tournament tournament;
    private final Scanner input = new Scanner(System.in);

    public GameUI(String vizierName) {
        this.tournament = new Tournament(vizierName);
    }

    /**
     * Starts the interactive command loop until the user exits.
     */
    public void start() {
        boolean active = true;

        while (active) {
            displayMenu();
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println(tournament.viewAvailableChampions());
                case "2" -> System.out.println(tournament.viewTeam());
                case "3" -> recruitChampion();
                case "4" -> releaseChampion();
                case "5" -> showChampionDetails();
                case "6" -> System.out.println(tournament.viewChallenges());
                case "7" -> showChallengeDetails();
                case "8" -> attemptChallenge();
                case "9" -> saveState();
                case "10" -> loadState();
                case "0" -> active = false;
                default -> System.out.println("Invalid selection. Try again.");
            }
        }

        System.out.println("Farewell, Vizier. May your realm prosper.");
    }

    private void displayMenu() {
        System.out.println("""
                === Realm Command Console ===
                
                1. List available champions
                2. View your active team
                3. Recruit a champion
                4. Retire a champion
                5. Inspect champion details
                6. Show all challenges
                7. View challenge details
                8. Resolve a challenge
                9. Save current progress
                10. Load previous progress
                0. Exit system
                """);
        System.out.print("Select an option: ");
    }

    // -------------------------------------------------------------------------
    // Champion actions
    // -------------------------------------------------------------------------

    private void recruitChampion() {
        System.out.print("Enter the champion’s name to recruit: ");
        String name = input.nextLine();
        boolean success = tournament.enterChampion(name);
        System.out.println(success
                ? "Champion successfully recruited."
                : "Recruitment failed. Insufficient funds or invalid name.");
    }

    private void releaseChampion() {
        System.out.print("Enter the champion’s name to retire: ");
        String name = input.nextLine();
        System.out.println(tournament.retireChampion(name));
    }

    private void showChampionDetails() {
        System.out.print("Enter champion name: ");
        String name = input.nextLine();
        System.out.println(tournament.getChampionDetails(name));
    }

    // -------------------------------------------------------------------------
    // Challenge actions
    // -------------------------------------------------------------------------

    private void showChallengeDetails() {
        try {
            System.out.print("Enter challenge number: ");
            int num = Integer.parseInt(input.nextLine());
            System.out.println(tournament.getChallengeDetails(num));
        } catch (NumberFormatException e) {
            System.out.println("Invalid format. Please enter a number.");
        }
    }

    private void attemptChallenge() {
        try {
            System.out.print("Enter challenge number to attempt: ");
            int num = Integer.parseInt(input.nextLine());
            int outcome = tournament.meetChallenge(num);

            switch (outcome) {
                case 0 -> System.out.println("Victory! Treasury now: " + tournament.getTreasury());
                case 1 -> System.out.println("Defeat. Treasury adjusted to: " + tournament.getTreasury());
                case 2 -> System.out.println("No suitable champion available for this challenge.");
                case 3 -> System.out.println("Total collapse. Treasury empty and no champions remain.");
                default -> System.out.println("Unknown challenge ID.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Input must be a number.");
        }
    }

    // -------------------------------------------------------------------------
    // Save / Load
    // -------------------------------------------------------------------------

    private void saveState() {
        System.out.print("Enter filename to save as: ");
        String filename = input.nextLine();
        boolean saved = tournament.saveGame(filename);
        System.out.println(saved ? "Progress saved successfully." : "Saving failed.");
    }

    private void loadState() {
        System.out.print("Enter filename to load: ");
        String filename = input.nextLine();
        boolean loaded = tournament.loadGame(filename);
        System.out.println(loaded ? "Game state restored." : "Failed to load file.");
    }
}
