import java.util.Scanner;

/**
 * Entry point for launching the CARE tournament system.[
 * Supports both text-based and GUI-based execution modes.
 */
public class App {

    public static void main(String[] args) {

        // Updated project identity for the alternate student version
        Teamwork teamwork = new Teamwork(
                "Arcane Vanguard",
                "Champions of the Realm – CARE Edition",
                "Meriem Boudebza"
        );
        System.out.println(teamwork);

        boolean guiMode = args.length > 0 && "--gui".equalsIgnoreCase(args[0]);

        if (guiMode) {
            String vizierName = (args.length > 1) ? args[1] : "Vizier";
            GameGUI.launch(vizierName);
        } else {
            Scanner input = new Scanner(System.in);
            System.out.print("Please enter the Vizier’s name: ");
            String typed = input.nextLine().trim();

            String vizier = typed.isEmpty() ? "Vizier" : typed;
            GameUI ui = new GameUI(vizier);
            ui.start();
        }
    }
}
