/**
 * Enumerates the primary categories of challenges encountered in the system.
 *
 * Each type reflects a different style of test, from intellectual or mystical
 * puzzles to physical combat or unpredictable wilderness encounters.
 */
public enum ChallengeType {

    MARTIAL,
    MYSTIC,
    POLITICAL,
    WILD,
    TRIAL;

    /**
     * Returns a clean, display-friendly version of the enum constant.
     *
     * Instead of relying on the raw enum name, this helper converts it into
     * a properly formatted label suitable for menus or UI elements.
     *
     * @return formatted label (e.g. "Martial", "Mystic")
     */
    public String getLabel() {
        String raw = this.name();
        String lower = raw.toLowerCase();

        // Capitalise first character manually for clarity
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
