import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Set up patient
        List<PatientProfile.RehabGoal> goals = new ArrayList<>();
        goals.add(PatientProfile.RehabGoal.PAIN_REDUCTION);
        goals.add(PatientProfile.RehabGoal.RETURN_TO_SPORT);

        PatientProfile patient = new PatientProfile(
            "Jane", "Doe", 35, "jane@email.com", 5712223337L,
            PatientProfile.InjuryType.ACL_TEAR,
            PatientProfile.MobilityLevel.LOW,
            goals
        );

        // Set up service
        ExerciseRepository repository = new ExerciseRepository();
        WorkoutService service = new WorkoutService(repository);

        // Test 1 — random workout
        System.out.println("=== Random Workout ===");
        Workout random = service.createRandomWorkout(patient, 3, LocalDate.now());
        System.out.println(random);

        // Test 2 — targeted workout (knee exercises only)
        System.out.println("=== Targeted Knee Workout ===");
        Workout targeted = service.createTargetedWorkout(
            patient, Exercise.TargetMuscleGroup.KNEE, 3, LocalDate.now());
        System.out.println(targeted);
    }
}

/*
 * ExerciseRepository   stores and provides exercises (your data source)
	WorkoutService       applies business logic (filtering, randomizing, assembling)
	Main                 consumes the service and prints results
 */
