import java.util.EnumSet;

/**
 * A scholar of the unseen—Mystic champions focus on spiritual insight,
 * ancient knowledge, and arcane rituals. They perform exceptionally well
 * when confronted with challenges that test intuition or magical awareness.
 *
 * These heroes leverage foresight and meditation to amplify their base power.
 */
public class MysticChampion extends Champion {

    public MysticChampion(String name,
                          String title,
                          String homeland,
                          int cost,
                          int insightLevel) {

        super(name,
                title,
                homeland,
                cost,
                insightLevel,
                EnumSet.of(ChallengeType.MYSTIC, ChallengeType.TRIAL));
    }

    /**
     * Mystic champions gain a substantial enhancement in MYSTIC trials,
     * reflecting their mastery of supernatural disciplines.
     * During general TRIAL challenges, their intuitive awareness
     * still grants a moderate benefit.
     */
    @Override
    public int getEffectivePower(Challenge challenge) {
        if (challenge == null) {
            return 0;
        }

        int arcaneBoost =
                (challenge.getType() == ChallengeType.MYSTIC)
                        ? 7      // major advantage in their specialised field
                        : 3;     // lighter bonus for trial-based intuition

        return Math.max(0, getCorePower() + arcaneBoost);
    }
}

