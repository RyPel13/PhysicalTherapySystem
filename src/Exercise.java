/**
 * Represents a single exercise with a variety of physical therapy characteristics.
 * Each exercise is automatically assigned a unique ID upon creation.
 *
 * <ul>
 *   <li>id, name, description</li>
 *   <li>targetMuscleGroup (enum: SHOULDER, KNEE, LOWER_BACK, etc.)</li>
 *   <li>difficultyLevel (BEGINNER, INTERMEDIATE, ADVANCED)</li>
 *   <li>durationSeconds, reps, sets</li>
 *   <li>videoUrl, imageUrl</li>
 *   <li>equipmentRequired (boolean)</li>
 * </ul>
 */
public class Exercise {

    private static int nextId = 1;

    private final int id;
    private String name;
    private String description;
    private TargetMuscleGroup targetMuscleGroup;
    private DifficultyLevel difficultyLevel;
    private DurationSeconds durationSeconds;
    private int reps;
    private Sets sets;
    private String videoUrl;
    private String imageUrl;
    private boolean equipmentRequired;

    /**
     * Constructs an Exercise with the specified attributes.
     * ID is automatically assigned and guaranteed to be unique.
     * Reps must be between 1 and 30, otherwise defaults to 10.
     *
     * @param name               the name of the exercise
     * @param description        a brief description of the exercise
     * @param targetMuscleGroup  the muscle group targeted by this exercise
     * @param difficultyLevel    the difficulty level of the exercise
     * @param durationSeconds    the duration of the exercise
     * @param reps               the number of repetitions (valid range: 1–30)
     * @param sets               the number of sets
     * @param videoUrl           URL to a demonstration video
     * @param imageUrl           URL to a demonstration image
     * @param equipmentRequired  whether equipment is required
     */
    public Exercise(String name, String description, TargetMuscleGroup targetMuscleGroup,
                    DifficultyLevel difficultyLevel, DurationSeconds durationSeconds,
                    int reps, Sets sets, String videoUrl, String imageUrl,
                    boolean equipmentRequired) {
        this.id = nextId++;
        this.name = name;
        this.description = description;
        this.targetMuscleGroup = targetMuscleGroup;
        this.difficultyLevel = difficultyLevel;
        this.durationSeconds = durationSeconds;
        this.reps = (reps >= 1 && reps <= 30) ? reps : 10; // Ternary Operator
        this.sets = sets;
        this.videoUrl = videoUrl;
        this.imageUrl = imageUrl;
        this.equipmentRequired = equipmentRequired;
    }
    
 // Constructor 2 — chained, when no media URLs are available yet
    public Exercise(String name, String description, TargetMuscleGroup targetMuscleGroup,
                    DifficultyLevel difficultyLevel, DurationSeconds durationSeconds,
                    int reps, Sets sets, boolean equipmentRequired) {
        this(name, description, targetMuscleGroup, difficultyLevel, durationSeconds,
             reps, sets, null, null, equipmentRequired);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    /** @return the unique ID of the exercise */
    public int getId() { return id; }

    /** @return the name of the exercise */
    public String getName() { return name; }

    /** @return the description of the exercise */
    public String getDescription() { return description; }

    /** @return the target muscle group */
    public TargetMuscleGroup getTargetMuscleGroup() { return targetMuscleGroup; }

    /** @return the difficulty level */
    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }

    /** @return the duration in seconds */
    public DurationSeconds getDurationSeconds() { return durationSeconds; }

    /** @return the number of reps */
    public int getReps() { return reps; }

    /** @return the number of sets */
    public Sets getSets() { return sets; }

    /** @return the video demonstration URL */
    public String getVideoUrl() { return videoUrl; }

    /** @return the image demonstration URL */
    public String getImageUrl() { return imageUrl; }

    /** @return whether equipment is required */
    public boolean isEquipmentRequired() { return equipmentRequired; }

    // ── Setters ───────────────────────────────────────────────────────────────

    /** @param name the new name */
    public void setName(String name) { this.name = name; }

    /** @param description the new description */
    public void setDescription(String description) { this.description = description; }

    /** @param targetMuscleGroup the new target muscle group */
    public void setTargetMuscleGroup(TargetMuscleGroup targetMuscleGroup) { this.targetMuscleGroup = targetMuscleGroup; }

    /** @param difficultyLevel the new difficulty level */
    public void setDifficultyLevel(DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    /** @param durationSeconds the new duration */
    public void setDurationSeconds(DurationSeconds durationSeconds) { this.durationSeconds = durationSeconds; }

    /**
     * Updates the reps if within the valid range of 1 to 30.
     *
     * @param reps the new rep count
     */
    public void setReps(int reps) {
        if (reps >= 1 && reps <= 30) {this.reps = reps;}
    }

    /** @param sets the new sets value */
    public void setSets(Sets sets) { this.sets = sets; }

    /** @param videoUrl the new video URL */
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    /** @param imageUrl the new image URL */
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    /** @param equipmentRequired whether equipment is now required */
    public void isEquipmentRequired(boolean equipmentRequired) { this.equipmentRequired = equipmentRequired; }

    // ── Enums ─────────────────────────────────────────────────────────────────

    /** Represents the muscle groups that an exercise can target. */
    public enum TargetMuscleGroup {
        SHOULDER, KNEE, LOWER_BACK, UPPER_BACK, FOOT, ANKLE, HIP, CORE 
    }

    /** Represents the difficulty level of an exercise. */
    public enum DifficultyLevel {
        BEGINNER, INTERMEDIATE, ADVANCED
    }

    /** Represents the fixed duration options for an exercise in seconds. */
    public enum DurationSeconds {
        THIRTY(30), FORTY_FIVE(45), SIXTY(60);

        private final int seconds;
        DurationSeconds(int seconds) { this.seconds = seconds; } // Set Seconds

        /** @return the duration as an integer value */
        public int getSeconds() { return seconds; } // Get Seconds
    }

    /** Represents the fixed set count options for an exercise. */
    public enum Sets {
        THREE(3), FOUR(4);

        private final int count;
        Sets(int count) { this.count = count; }

        /** @return the set count as an integer value */
        public int getCount() { return count; }
    }

    // ── toString ──────────────────────────────────────────────────────────────

    /**
     * Returns a string representation of the exercise
     * in the format "id, name, muscleGroup, difficulty, duration, reps, sets, equipment".
     *
     * @return a formatted string representation
     */
    @Override
    public String toString() {
        return id + ", " + name + ", " + targetMuscleGroup + ", " + difficultyLevel
                + ", " + durationSeconds.getSeconds() + "s, " + reps + " reps, "
                + sets.getCount() + " sets, equipment=" + equipmentRequired;
    }
}