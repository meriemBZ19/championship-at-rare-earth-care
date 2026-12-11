import java.util.EnumSet;

/**
 * A disciplined combatant trained in traditional warfare and physical mastery.
 * Warriors channel endurance, technique, and battlefield discipline to achieve
 * superior results when confronted with direct martial confrontations.
 *
 * Their training also grants them moderate competence in generic trial scenarios.
 */
public class WarriorChampion extends Champion {

    public WarriorChampion(String name,
                           String title,
                           String homeland,
                           int cost,
                           int strengthRating) {

        super(name,
                title,
                homeland,
                cost,
                strengthRating,
                EnumSet.of(ChallengeType.MARTIAL, ChallengeType.TRIAL));
    }

    /**
     * Warriors gain a significant advantage in MARTIAL challenges where
     * physical skill and combat experience dominate. In TRIAL-type situations,
     * they receive only a light tactical bonus.
     */
    @Override
    public int getEffectivePower(Challenge challenge) {
        if (challenge == null) {
            return 0;
        }

        int combatBonus =
                (challenge.getType() == ChallengeType.MARTIAL)
                        ? 8      // strong martial focus
                        : 2;     // minor tactical advantage

        return Math.max(0, getCorePower() + combatBonus);
    }
}
