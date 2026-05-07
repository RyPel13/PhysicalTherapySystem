import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service layer responsible for creating and managing workouts.
 * Applies business logic such as filtering by mobility level
 * and randomizing exercise order.
 * 
 * The key thing to notice is that WorkoutService doesn't care where exercises come from — it just asks the 
 * repository. This makes it easy to swap the in-memory repository for a real database later without 
 * touching the service logic at all.
 * 
 * Think of it as the brain of your application. Your classes (Person, Exercise, Workout) are just data containers. 
 * The service layer is where the actual work happens — creating workouts, filtering exercises, validating business 
 * rules, and so on. It sits between your data and whatever calls it (a Main class now, a REST API later).
 */
public class WorkoutService {

    private ExerciseRepository repository;

    /**
     * Constructs a WorkoutService with the given exercise repository.
     *
     * @param repository the source of available exercises
     */
    public WorkoutService(ExerciseRepository repository) {
        this.repository = repository;
    }

    /**
     * Creates a manual workout from a provided list of exercises.
     *
     * @param patient   the patient this workout is assigned to
     * @param exercises the specific exercises to include
     * @param date      the scheduled date
     * @return the assembled Workout
     */
    public Workout createManualWorkout(PatientProfile patient, List<Exercise> exercises, LocalDate date) {
        Workout workout = new Workout(patient, date);
        for (Exercise e : exercises) {
            workout.addExercise(e);
        }
        return workout;
    }

    /**
     * Creates a randomized workout appropriate for the patient's mobility level.
     * Filters exercises from the full repository before shuffling.
     *
     * @param patient           the patient this workout is for
     * @param numberOfExercises how many exercises to include
     * @param date              the scheduled date
     * @return a randomized Workout
     */
    public Workout createRandomWorkout(PatientProfile patient, int numberOfExercises, LocalDate date) {
        List<Exercise> pool = repository.getAllExercises();
        List<Exercise> filtered = filterByMobility(pool, patient.getMobilityLevel());

        Collections.shuffle(filtered);

        Workout workout = new Workout(patient, date);
        int count = Math.min(numberOfExercises, filtered.size());
        for (int i = 0; i < count; i++) {
            workout.addExercise(filtered.get(i));
        }
        workout.setRandomized(true);
        return workout;
    }

    /**
     * Creates a workout targeting a specific muscle group,
     * filtered by the patient's mobility level.
     *
     * @param patient           the patient this workout is for
     * @param group             the muscle group to target
     * @param numberOfExercises how many exercises to include
     * @param date              the scheduled date
     * @return a targeted Workout
     */
    public Workout createTargetedWorkout(PatientProfile patient, Exercise.TargetMuscleGroup group,
                                          int numberOfExercises, LocalDate date) {
        List<Exercise> pool = repository.getByMuscleGroup(group);
        List<Exercise> filtered = filterByMobility(pool, patient.getMobilityLevel());

        Workout workout = new Workout(patient, date);
        int count = Math.min(numberOfExercises, filtered.size());
        for (int i = 0; i < count; i++) {
            workout.addExercise(filtered.get(i));
        }
        return workout;
    }

    /**
     * Filters a list of exercises based on the patient's mobility level.
     * LOW    → BEGINNER only
     * MODERATE → BEGINNER and INTERMEDIATE
     * FULL   → all difficulties
     *
     * @param exercises     the pool of exercises to filter
     * @param mobilityLevel the patient's current mobility level
     * @return filtered list appropriate for the patient
     */
    private List<Exercise> filterByMobility(List<Exercise> exercises, PatientProfile.MobilityLevel mobilityLevel) {
        List<Exercise> result = new ArrayList<>();
        for (Exercise e : exercises) {
            if (isAppropriate(e, mobilityLevel)) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Determines whether an exercise is appropriate for a given mobility level. Helper Method.
     *
     * @param e             the exercise to evaluate
     * @param mobilityLevel the patient's mobility level
     * @return true if appropriate, false otherwise
     */
    private boolean isAppropriate(Exercise e, PatientProfile.MobilityLevel mobilityLevel) {
        return switch (mobilityLevel) {
            case LOW      -> e.getDifficultyLevel() == Exercise.DifficultyLevel.BEGINNER;
            case MODERATE -> e.getDifficultyLevel() != Exercise.DifficultyLevel.ADVANCED;
            case FULL     -> true;
        };
    }
}
