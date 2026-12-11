import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

/**
 * Represents basic metadata about the student group or individual submitting
 * the coursework. This structure is printed on application launch so the
 * assessor can clearly identify the submission.
 */
public final class Teamwork {

    private final String groupName;
    private final String projectTitle;
    private final String[] participantList;

    public Teamwork(String groupName, String projectTitle, String... participantList) {
        this.groupName = Objects.requireNonNull(groupName, "groupName must not be null");
        this.projectTitle = Objects.requireNonNull(projectTitle, "projectTitle must not be null");
        this.participantList = Objects.requireNonNull(participantList, "participantList must not be null");
    }

    /**
     * Returns a defensive copy of the participant list.
     */
    public String[] getParticipants() {
        return Arrays.copyOf(participantList, participantList.length);
    }

    /**
     * Produces a readable summary of the coursework identity, including
     * the group name, project title, and students involved.
     */
    @Override
    public String toString() {
        StringJoiner builder = new StringJoiner(", ");
        for (String s : participantList) {
            builder.add(s);
        }
        return "Group: " + groupName +
                " | Project: " + projectTitle +
                " | Members: " + builder;
    }
}
