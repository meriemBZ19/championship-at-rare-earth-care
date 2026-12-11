/**
 * CARE Interface
 * 
 * This interface defines all functionalities required by the Vizier (player)
 * to interact with the Championship at Rare Earth (CARE) system.
 * 
 * It represents the "front-end accessible" API for managing champions,
 * challenges, and treasury operations. 
 * 
 * All return types are primitive or String-based to reduce coupling,
 * as required by the specification.
 */
public interface CARE {

    /**
     * Attempts to enter (recruit) a champion into the Vizier's team.
     *
     * @param championName the name of the champion
     * @return true if the champion is successfully entered; false otherwise
     */
    boolean enterChampion(String championName);

    /**
     * Attempts to retire a champion from the Vizier's team.
     * Retiring returns half of the champion’s entry fee to the treasury.
     *
     * @param championName the name of the champion to retire
     * @return a message indicating success or reason for failure
     */
    String retireChampion(String championName);

    /**
     * Allows the Vizier to meet a challenge identified by its number.
     * The system automatically selects the first suitable champion.
     *
     * @param challengeNo the challenge number
     * @return an integer result code:
     *         0 = challenge won
     *         1 = challenge lost (skill)
     *         2 = no suitable champion
     *         3 = rare earth defeated
     *         -1 = invalid challenge
     */
    int meetChallenge(int challengeNo);

    /**
     * Retrieves the current balance of the treasury.
     *
     * @return the treasury balance in gulden
     */
    int getTreasury();

    /**
     * Retrieves a formatted string showing all champions currently 
     * entered in the Vizier’s team, along with their states.
     *
     * @return team summary as a String
     */
    String viewTeam();

    /**
     * Retrieves a formatted list of all available champions 
     * still in the reserve list.
     *
     * @return a String containing reserve champion details
     */
    String viewAvailableChampions();

    /**
     * Retrieves details of all challenges the Vizier may choose from.
     *
     * @return a String containing all challenge details
     */
    String viewChallenges();

    /**
     * Retrieves detailed information about a single challenge.
     *
     * @param challengeNo challenge identifier
     * @return a formatted String describing the challenge, or
     *         an error message if invalid
     */
    String getChallengeDetails(int challengeNo);

    /**
     * Retrieves details about a specific champion.
     *
     * @param championName name of the champion
     * @return detailed champion information as a String
     */
    String getChampionDetails(String championName);

    /**
     * Persists the current tournament state to disk using Java serialization.
     *
     * @param filename destination filename (relative or absolute)
     * @return true if the tournament was written successfully; false otherwise
     */
    boolean saveGame(String filename);

    /**
     * Loads the tournament state from a file produced by saveGame().
     *
     * @param filename source filename
     * @return true if the tournament was restored successfully; false otherwise
     */
    boolean loadGame(String filename);
}
