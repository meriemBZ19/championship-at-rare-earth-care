import java.util.EnumSet;

/**
 * A primal hero who thrives in chaotic and instinct-driven encounters.
 *
 * This type of champion excels when the challenge demands raw physical instinct
 * rather than precision or diplomacy. Their natural ferocity gives them an
 * additional surge of power under certain challenge categories.
 */
public class BeastChampion extends Champion {

    public BeastChampion(String name,
                         String title,
                         String homeland,
                         int fee,
                         int powerRating) {

        super(name,
                title,
                homeland,
                fee,
                powerRating,
                EnumSet.of(ChallengeType.WILD, ChallengeType.TRIAL));
    }

    /**
     * Beast champions gain noticeable boosts when facing WILD challenges.
     * In other categories where they are still eligible (e.g., TRIAL),
     * they receive a smaller instinct bonus.
     */
    @Override
    public int getEffectivePower(Challenge challenge) {
        if (challenge == null) {
            return 0;
        }

        int instinctBoost =
                (challenge.getType() == ChallengeType.WILD)
                        ? 5         // higher reward for their natural domain
                        : 1;        // minimal instinct bonus elsewhere

        return Math.max(0, getCorePower() + instinctBoost);
    }
}
