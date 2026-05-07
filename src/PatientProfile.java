import java.util.ArrayList;
import java.util.List;

/**
 * Represents the clinical snapshot of a patient.
 * Contains the essential information a physical therapist needs
 * before designing a workout, including injury type, mobility level, and rehab goals.
 */
public class PatientProfile extends Person {

    private InjuryType injuryType;
    private MobilityLevel mobilityLevel;
    private List<RehabGoal> goals = new ArrayList<>();

    /**
     * Constructs a PatientProfile with the specified clinical attributes.
     *
     * @param injuryType    the type of injury the patient has
     * @param mobilityLevel the patient's current level of mobility
     * @param goals         the list of rehabilitation goals for the patient
     */
    public PatientProfile(String firstName, String lastName, int age, String email, long phoneNumber, 
    		InjuryType injuryType, MobilityLevel mobilityLevel, List<RehabGoal> goals) {
    	super(firstName, lastName, age, email, phoneNumber);
        this.injuryType = injuryType;
        this.mobilityLevel = mobilityLevel;
        this.goals = goals;
    }

    /**
     * Represents the types of injuries a patient may have.
     */
    public enum InjuryType {
        ACL_TEAR,
        ROTATOR_CUFF_STRAIN,
        LOWER_BACK_PAIN,
        TENNIS_ELBOW,
        PLANTAR_FASCIITIS,
        MENISCUS_TEAR,
        SHOULDER_IMPINGEMENT
    }

    /**
     * Represents the patient's current level of physical mobility.
     */
    public enum MobilityLevel {
        LOW,
        MODERATE,
        FULL
    }

    /**
     * Represents the rehabilitation goals a patient may be working toward.
     */
    public enum RehabGoal {
        PAIN_REDUCTION,
        RETURN_TO_SPORT,
        POST_SURGERY_RECOVERY,
        IMPROVE_RANGE_OF_MOTION,
        STRENGTH_REBUILDING
    }

    /**
     * Returns the patient's injury type.
     *
     * @return the injury type
     */
    public InjuryType getInjuryType() {return injuryType;}

    /**
     * Returns the patient's mobility level.
     *
     * @return the mobility level
     */
    public MobilityLevel getMobilityLevel() {return mobilityLevel;}

    /**
     * Returns the patient's list of rehabilitation goals.
     *
     * @return the list of rehab goals
     */
    public List<RehabGoal> getRehabGoals() {return goals;}

    /**
     * Updates the patient's injury type.
     *
     * @param injuryType the new injury type
     */
    public void setInjuryType(InjuryType injuryType) {this.injuryType = injuryType;}

    /**
     * Updates the patient's mobility level.
     *
     * @param mobilityLevel the new mobility level
     */
    public void setMobilityLevel(MobilityLevel mobilityLevel) {this.mobilityLevel = mobilityLevel;}

    /**
     * Updates the patient's list of rehabilitation goals.
     *
     * @param goals the new list of rehab goals
     */
    public void setRehabGoals(List<RehabGoal> goals) {this.goals = goals;}

    /**
     * Returns a string representation of the patient profile
     * in the format "injuryType, mobilityLevel, [goals]".
     *
     * @return a formatted string representation of the profile
     */
    @Override
    public String toString() {return injuryType + ", " + mobilityLevel + ", " + goals;}
}