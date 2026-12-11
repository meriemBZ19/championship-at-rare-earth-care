import java.util.EnumSet;

/**
 * A tactful and composed hero who excels in negotiations, councils,
 * and situations demanding strategy over strength.
 *
 * Diplomatic champions rely on influence rather than brute power.
 * They receive noticeable boosts whenever a challenge involves
 * political reasoning or social leverage.
 */
public class DiplomatChampion extends Champion {

    public DiplomatChampion(String name,
                            String title,
                            String homeland,
                            int recruitmentCost,
                            int influenceRating) {

        super(name,
                title,
                homeland,
                recruitmentCost,
                influenceRating,
                EnumSet.of(ChallengeType.POLITICAL, ChallengeType.TRIAL));
    }

    /**
     * Diplomat champions gain a sizeable advantage in POLITICAL challenges.
     * In other eligible categories (such as TRIAL), they operate with a mild
     * persuasion bonus.
     */
    @Override
    public int getEffectivePower(Challenge challenge) {
        if (challenge == null) {
            return 0;
        }

        int persuasionBoost =
                (challenge.getType() == ChallengeType.POLITICAL)
                        ? 6      // strong benefit in their domain
                        : 2;     // soft bonus when their skills partly apply

        return Math.max(0, getCorePower() + persuasionBoost);
    }
}

