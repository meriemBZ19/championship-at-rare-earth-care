import java.util.EnumSet;

/**
 * Rogues are adaptable, opportunistic fighters who rely on agility,
 * improvisation, and quick thinking rather than mastery of any single field.
 *
 * They do not specialise strongly, but their versatility grants them
 * a consistent boost regardless of the challenge category.
 */
public class RogueChampion extends Champion {

    public RogueChampion(String name,
                         String title,
                         String homeland,
                         int cost,
                         int adaptability) {

        super(name,
                title,
                homeland,
                cost,
                adaptability,
                EnumSet.of(
                        ChallengeType.MYSTIC,
                        ChallengeType.MARTIAL,
                        ChallengeType.POLITICAL,
                        ChallengeType.WILD,
                        ChallengeType.TRIAL));
    }

    /**
     * Rogues apply a steady, all-purpose advantage to every challenge.
     * Rather than excelling in one specific domain, they maintain reliable
     * performance through skill, cunning, and resourcefulness.
     */
    @Override
    public int getEffectivePower(Challenge challenge) {
        if (challenge == null) {
            return 0;
        }

        int versatilityBonus = 4;   // Balanced, non-specialised boost
        return Math.max(0, getCorePower() + versatilityBonus);
    }
}
