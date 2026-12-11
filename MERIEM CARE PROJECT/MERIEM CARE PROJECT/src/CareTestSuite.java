/**
 * Lightweight regression tests for Tournament functionality.
 */
public final class CareTestSuite {

    public static void main(String[] args) {
        Tournament tournament = new Tournament("Tester");
        assert tournament.viewAvailableChampions().contains("Aurelia");
        boolean entered = tournament.enterChampion("Aurelia");
        assert entered;
        assert tournament.viewTeam().contains("Aurelia");
        String retireMessage = tournament.retireChampion("Aurelia");
        assert retireMessage.contains("retired");

        int invalid = tournament.meetChallenge(999);
        assert invalid == -1;

        System.out.println("All lightweight tests passed.");
    }
}

