import java.io.Serializable;
import java.util.Objects;

/**
 * Immutable record describing a single scenario that the Vizier's selected
 * hero must attempt. Each challenge contains the necessary metadata:
 *   - identification number
 *   - title
 *   - challenge category
 *   - difficulty threshold
 *   - treasury reward on success
 *   - treasury penalty on failure
 *   - short narrative description for display
 *
 * Challenges are treated as lightweight value objects with no behaviour
 * beyond storing and presenting this information.
 */
public final class Challenge implements Serializable {

    private final int number;
    private final String title;
    private final ChallengeType category;
    private final int difficulty;
    private final int reward;
    private final int penalty;
    private final String narrative;

    public Challenge(int number,
                     String title,
                     ChallengeType category,
                     int difficulty,
                     int reward,
                     int penalty,
                     String narrative) {

        this.number = number;
        this.title = Objects.requireNonNull(title, "title cannot be null");
        this.category = Objects.requireNonNull(category, "category cannot be null");
        this.difficulty = difficulty;
        this.reward = reward;
        this.penalty = penalty;
        this.narrative = Objects.requireNonNull(narrative, "narrative cannot be null");
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return title;
    }

    public ChallengeType getType() {
        return category;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getReward() {
        return reward;
    }

    public int getPenalty() {
        return penalty;
    }

    public String getDescription() {
        return narrative;
    }

    /**
     * Formats the challenge information into a single readable line suitable
     * for menu listings, debugging output, or challenge summaries.
     */
    @Override
    public String toString() {
        return String.format(
                "#%d %s [%s] | difficulty %d | reward %d | penalty %d | %s",
                number,
                title,
                category.getLabel(),
                difficulty,
                reward,
                penalty,
                narrative
        );
    }
}
