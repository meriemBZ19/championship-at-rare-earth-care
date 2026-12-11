import java.io.Serializable;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/**
 * Base abstract class representing a recruitable Hero.
 *
 * Each hero (champion) has:
 *  - a unique identity (name, title, origin)
 *  - fixed traits (fee, power rating)
 *  - preferred challenge categories (specialties)
 *  - a dynamic state during the tournament lifecycle
 *
 * Subclasses define how their effective power is calculated.
 */
public abstract class Champion implements Serializable {

    private final String name;
    private final String title;
    private final String homeland;
    private final int entryCost;
    private final int corePower;
    private final Set<ChallengeType> specialties;
    private ChampionState state;

    protected Champion(String name,
                       String title,
                       String homeland,
                       int entryCost,
                       int corePower,
                       Set<ChallengeType> specialties) {

        this.name = Objects.requireNonNull(name, "name must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.homeland = Objects.requireNonNull(homeland, "homeland must not be null");

        this.entryCost = entryCost;
        this.corePower = corePower;

        // Create an internal unmodifiable copy for safety
        this.specialties = Collections.unmodifiableSet(EnumSet.copyOf(specialties));

        this.state = ChampionState.RESERVE;
    }

    public String getName() {
        return name;
    }

    public ChampionState getState() {
        return state;
    }

    public void setState(ChampionState newState) {
        this.state = newState;
    }

    public boolean isInTeam() {
        return state == ChampionState.TEAM;
    }

    public boolean isAvailable() {
        return state.isReusable();
    }

    public int getEntryCost() {
        return entryCost;
    }

    public int getCorePower() {
        return corePower;
    }

    public String getTitle() {
        return title;
    }

    public String getHomeland() {
        return homeland;
    }

    public Set<ChallengeType> getSpecialties() {
        return specialties;
    }

    /**
     * Determines the effective power used against a challenge.
     * Each subclass defines its own calculation method (e.g., bonus multipliers).
     *
     * @param challenge The challenge being attempted.
     * @return computed power, guaranteed ≥ 0
     */
    public abstract int getEffectivePower(Challenge challenge);

    /**
     * Checks whether this champion is eligible to attempt a challenge.
     * They must be in the active team AND either:
     *  - specialised in the challenge's type, OR
     *  - have the generic TRIAL specialty.
     *
     * @param challenge challenge under consideration
     * @return true if the champion should be allowed to try
     */
    public boolean canAttempt(Challenge challenge) {
        if (challenge == null) {
            return false;
        }
        return isInTeam() &&
                (specialties.contains(challenge.getType()) ||
                        specialties.contains(ChallengeType.TRIAL));
    }

    /** Called when the champion is officially recruited. */
    public void enlist() {
        state = ChampionState.TEAM;
    }

    /** Champion exits by choice. */
    public void retire() {
        state = ChampionState.RETIRED;
    }

    /** Champion is marked as defeated after losing a challenge. */
    public void defeat() {
        state = ChampionState.DEFEATED;
    }

    @Override
    public String toString() {
        return name + " — " + title + " from " + homeland +
                " [" + state + ", fee: " + entryCost + "]";
    }
}
