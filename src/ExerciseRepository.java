import java.util.ArrayList;
import java.util.List;

/**
 * Acts as the in-memory data source for all available exercises.
 * This will later be replaced by a database repository.
 */
public class ExerciseRepository {

    private List<Exercise> exercises = new ArrayList<>();

    /**
     * Constructs the repository and loads all default exercises.
     */
    public ExerciseRepository() {
        loadExercises();
    }

    /**
     * Returns all exercises in the repository.
     *
     * @return the full list of exercises
     */
    public List<Exercise> getAllExercises() {
        return exercises;
    }

    /**
     * Returns all exercises matching the given muscle group.
     *
     * @param group the target muscle group to filter by
     * @return filtered list of exercises
     */
    public List<Exercise> getByMuscleGroup(Exercise.TargetMuscleGroup group) {
        List<Exercise> result = new ArrayList<>();
        for (Exercise e : exercises) {
            if (e.getTargetMuscleGroup() == group) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Returns all exercises matching the given difficulty level.
     *
     * @param level the difficulty level to filter by
     * @return filtered list of exercises
     */
    public List<Exercise> getByDifficulty(Exercise.DifficultyLevel level) {
        List<Exercise> result = new ArrayList<>();
        for (Exercise e : exercises) {
            if (e.getDifficultyLevel() == level) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Loads the default set of exercises into the repository.
     */
    private void loadExercises() {
        exercises.add(new Exercise("Quad Sets", "Tighten quad muscle",
            Exercise.TargetMuscleGroup.KNEE, Exercise.DifficultyLevel.BEGINNER,
            Exercise.DurationSeconds.THIRTY, 15, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Straight Leg Raise", "Lift leg while lying flat",
            Exercise.TargetMuscleGroup.KNEE, Exercise.DifficultyLevel.BEGINNER,
            Exercise.DurationSeconds.FORTY_FIVE, 12, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Clamshell", "Lie on side, lift top knee",
            Exercise.TargetMuscleGroup.HIP, Exercise.DifficultyLevel.BEGINNER,
            Exercise.DurationSeconds.THIRTY, 15, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Glute Bridge", "Lie flat, push hips upward",
            Exercise.TargetMuscleGroup.HIP, Exercise.DifficultyLevel.INTERMEDIATE,
            Exercise.DurationSeconds.FORTY_FIVE, 12, Exercise.Sets.FOUR, false));

        exercises.add(new Exercise("Bird Dog", "On all fours, extend opposite arm and leg",
            Exercise.TargetMuscleGroup.CORE, Exercise.DifficultyLevel.INTERMEDIATE,
            Exercise.DurationSeconds.FORTY_FIVE, 10, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Pendulum Swing", "Relax shoulder, swing arm gently",
            Exercise.TargetMuscleGroup.SHOULDER, Exercise.DifficultyLevel.BEGINNER,
            Exercise.DurationSeconds.THIRTY, 20, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Wall Squat", "Slide back down a wall to 90 degrees",
            Exercise.TargetMuscleGroup.KNEE, Exercise.DifficultyLevel.INTERMEDIATE,
            Exercise.DurationSeconds.SIXTY, 10, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Dead Bug", "Lie flat, lower opposite arm and leg",
            Exercise.TargetMuscleGroup.CORE, Exercise.DifficultyLevel.INTERMEDIATE,
            Exercise.DurationSeconds.FORTY_FIVE, 10, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Single Leg Balance", "Stand on one leg, hold position",
            Exercise.TargetMuscleGroup.ANKLE, Exercise.DifficultyLevel.ADVANCED,
            Exercise.DurationSeconds.SIXTY, 5, Exercise.Sets.THREE, false));

        exercises.add(new Exercise("Shoulder Press", "Press light weight overhead",
            Exercise.TargetMuscleGroup.SHOULDER, Exercise.DifficultyLevel.ADVANCED,
            Exercise.DurationSeconds.FORTY_FIVE, 10, Exercise.Sets.FOUR, true));
    }
}