/**
 * Represents the lifecycle of a Champion relative to the Vizier.
 */
public enum ChampionState {
    /**
     * Champion has not yet been hired by the Vizier.
     */
    RESERVE,

    /**
     * Champion currently serves in the Vizier's active team.
     */
    TEAM,

    /**
     * Champion was defeated while attempting a challenge.
     */
    DEFEATED,

    /**
     * Champion was voluntarily retired and returned to the reserves.
     */
    RETIRED;

    /**
     * Returns true if the champion can be entered into the team again.
     *
     * @return true when reusable
     */
    public boolean isReusable() {
        return this == RESERVE || this == RETIRED;
    }
}

