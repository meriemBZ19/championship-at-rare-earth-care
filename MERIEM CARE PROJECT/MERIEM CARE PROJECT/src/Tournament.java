import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

/**
 * Central controller for managing the CARE tournament flow.
 *
 * This class coordinates:
 *  - treasury updates
 *  - hiring and retiring champions
 *  - resolving challenges
 *  - storing/loading game progress
 *
 * It acts as the concrete implementation of the CARE interface.
 */
public class Tournament implements CARE, Serializable {

    private static final long serialVersionUID = 2L;
    private static final int INITIAL_FUNDS = 850;

    private String vizier;
    private int treasury;
    private Map<String, Champion> championPool;
    private Map<Integer, Challenge> challengeMap;
    private List<String> activityLog;

    public Tournament(String vizierName) {
        initialise(vizierName);
        registerChampions();
        registerChallenges();
    }

    /**
     * Alternate constructor that attempts to load challenges from file.
     * If the file fails to parse, default challenge set is used.
     */
    public Tournament(String vizierName, String challengeFile) {
        initialise(vizierName);
        registerChampions();
        if (!loadChallengeFile(challengeFile)) {
            registerChallenges();
        }
    }

    private void initialise(String vizierName) {
        this.vizier = Objects.requireNonNull(vizierName);
        this.treasury = INITIAL_FUNDS;
        this.championPool = new LinkedHashMap<>();
        this.challengeMap = new LinkedHashMap<>();
        this.activityLog = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Champion management
    // -------------------------------------------------------------------------

    @Override
    public boolean enterChampion(String name) {
        Champion hero = locateChampion(name);
        if (hero == null || !hero.isAvailable()) {
            return false;
        }
        if (hero.getEntryCost() > treasury) {
            return false;
        }
        treasury -= hero.getEntryCost();
        hero.enlist();
        activityLog.add("Recruited: " + hero.getName());
        return true;
    }

    @Override
    public String retireChampion(String name) {
        Champion hero = locateChampion(name);
        if (hero == null) {
            return "Champion not found: " + name;
        }
        if (!hero.isInTeam()) {
            return hero.getName() + " is not active in your team.";
        }
        hero.retire();
        int refund = hero.getEntryCost() / 2;
        treasury += refund;
        activityLog.add("Retired: " + hero.getName() + ", refund " + refund);
        return hero.getName() + " retired. Treasury refunded " + refund + " gulden.";
    }

    // -------------------------------------------------------------------------
    // Challenge handling
    // -------------------------------------------------------------------------

    @Override
    public int meetChallenge(int challengeNumber) {
        Challenge challenge = challengeMap.get(challengeNumber);
        if (challenge == null) {
            return -1;
        }

        Optional<Champion> candidate =
                championPool.values().stream()
                        .filter(Champion::isInTeam)
                        .filter(c -> c.canAttempt(challenge))
                        .findFirst();

        if (candidate.isEmpty()) {
            return 2; // No eligible champion
        }

        Champion hero = candidate.get();
        int power = hero.getEffectivePower(challenge);

        if (power >= challenge.getDifficulty()) {
            treasury += challenge.getReward();
            activityLog.add(hero.getName() + " succeeded in " + challenge.getName());
            return 0; // win
        } else {
            treasury = Math.max(0, treasury - challenge.getPenalty());
            hero.defeat();
            activityLog.add(hero.getName() + " failed " + challenge.getName());
            if (treasury == 0 && activeTeamCount() == 0) {
                return 3; // lost everything
            }
            return 1; // loss
        }
    }

    @Override
    public int getTreasury() {
        return treasury;
    }

    // -------------------------------------------------------------------------
    // Display helpers
    // -------------------------------------------------------------------------

    @Override
    public String viewTeam() {
        StringJoiner list = new StringJoiner(System.lineSeparator());
        championPool.values().stream()
                .filter(Champion::isInTeam)
                .forEach(c -> list.add(summaryChampion(c)));
        return list.length() == 0 ? "(Team Empty)" : list.toString();
    }

    @Override
    public String viewAvailableChampions() {
        StringJoiner list = new StringJoiner(System.lineSeparator());
        championPool.values().stream()
                .filter(Champion::isAvailable)
                .sorted(Comparator.comparing(Champion::getEntryCost))
                .forEach(c -> list.add(summaryChampion(c)));
        return list.length() == 0 ? "No free champions." : list.toString();
    }

    @Override
    public String viewChallenges() {
        StringJoiner list = new StringJoiner(System.lineSeparator());
        challengeMap.values().stream()
                .sorted(Comparator.comparingInt(Challenge::getNumber))
                .forEach(c -> list.add(c.toString()));
        return list.toString();
    }

    @Override
    public String getChallengeDetails(int number) {
        Challenge c = challengeMap.get(number);
        return (c == null) ? "Invalid challenge ID: " + number : c.toString();
    }

    @Override
    public String getChampionDetails(String name) {
        Champion c = locateChampion(name);
        return (c == null) ? "Unknown champion: " + name : detailedChampion(c);
    }

    // -------------------------------------------------------------------------
    // Save / Load
    // -------------------------------------------------------------------------

    @Override
    public boolean saveGame(String file) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(this);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public boolean loadGame(String file) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (obj instanceof Tournament loaded) {
                importState(loaded);
                return true;
            }
            return false;
        } catch (IOException | ClassNotFoundException e) {
            return false;
        }
    }

    // -------------------------------------------------------------------------
    // Internal utilities
    // -------------------------------------------------------------------------

    private int activeTeamCount() {
        return (int) championPool.values().stream().filter(Champion::isInTeam).count();
    }

    private Champion locateChampion(String name) {
        if (name == null) return null;
        return championPool.get(name.toLowerCase(Locale.ROOT));
    }

    private String summaryChampion(Champion c) {
        return String.format("%s (%s) – power %d, cost %d, [%s]",
                c.getName(),
                c.getTitle(),
                c.getCorePower(),
                c.getEntryCost(),
                c.getState());
    }

    private String detailedChampion(Champion c) {
        return summaryChampion(c) + " | Specialties: " + c.getSpecialties();
    }

    // -------------------------------------------------------------------------
    // Champion Registration (NEW names + NEW stats)
    // -------------------------------------------------------------------------

    private void registerChampions() {
        addChampion(new MysticChampion("Arden", "The Veilstorm", "Lunareth", 140, 19));
        addChampion(new WarriorChampion("Kaelor", "Bladebound", "Ravaryn", 95, 15));
        addChampion(new DiplomatChampion("Maelis", "Silver Envoy", "Thialora", 105, 14));
        addChampion(new BeastChampion("Rokhan", "Fang of Duskwild", "Cindervale", 75, 12));
        addChampion(new RogueChampion("Sylvi", "Whispertrail", "Nocthaven", 85, 13));
        addChampion(new MysticChampion("Verin", "Starseer", "Astrielle", 150, 20));
        addChampion(new WarriorChampion("Darius", "Oathbearer", "Khordin", 65, 11));
    }

    private void addChampion(Champion c) {
        championPool.put(c.getName().toLowerCase(Locale.ROOT), c);
    }

    // -------------------------------------------------------------------------
    // Challenge Registration (NEW names + NEW descriptions)
    // -------------------------------------------------------------------------

    private void registerChallenges() {
        challengeMap.put(1, new Challenge(
                1, "Echoes of the Astral Gate", ChallengeType.MYSTIC, 17, 130, 70,
                "Interpret shifting astral symbols to stabilise an ancient portal."));
        challengeMap.put(2, new Challenge(
                2, "Ramparts of Ashenfall", ChallengeType.MARTIAL, 16, 160, 80,
                "Lead troops to reinforce Ashenfall's collapsing fortress walls."));
        challengeMap.put(3, new Challenge(
                3, "Covenant of Voices", ChallengeType.POLITICAL, 15, 140, 60,
                "Negotiate between rival houses to prevent a diplomatic breakdown."));
        challengeMap.put(4, new Challenge(
                4, "Roots of the Worldtree", ChallengeType.TRIAL, 18, 190, 85,
                "Prove your spirit’s resilience beneath the sacred Worldtree."));
        challengeMap.put(5, new Challenge(
                5, "Hunt of the Crimson Prowler", ChallengeType.WILD, 14, 115, 55,
                "Track a legendary beast said to vanish between realms."));
    }

    // -------------------------------------------------------------------------
    // File loader (unchanged behaviour, rewritten style)
    // -------------------------------------------------------------------------

    private boolean loadChallengeFile(String filename) {
        challengeMap.clear();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filename), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 7) continue;

                int num = Integer.parseInt(parts[0].trim());
                String nm = parts[1].trim();
                ChallengeType type = ChallengeType.valueOf(parts[2].trim().toUpperCase(Locale.ROOT));
                int diff = Integer.parseInt(parts[3].trim());
                int reward = Integer.parseInt(parts[4].trim());
                int penalty = Integer.parseInt(parts[5].trim());
                String desc = parts[6].trim();

                challengeMap.put(num, new Challenge(num, nm, type, diff, reward, penalty, desc));
            }
            return !challengeMap.isEmpty();

        } catch (IOException | IllegalArgumentException ex) {
            return false;
        }
    }

    private void importState(Tournament other) {
        this.vizier = other.vizier;
        this.treasury = other.treasury;

        this.championPool = new LinkedHashMap<>();
        other.championPool.forEach(this.championPool::put);

        this.challengeMap = new LinkedHashMap<>();
        other.challengeMap.forEach(this.challengeMap::put);

        this.activityLog = new ArrayList<>(other.activityLog);
    }
}
