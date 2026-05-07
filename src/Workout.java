import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a physical therapy workout assigned to a patient.
 * A workout contains an ordered list of exercises, a scheduled date,
 * and metadata such as whether it was randomized and its total duration.
 *
 * <ul>
 *   <li>exercises — the list of exercises in this workout</li>
 *   <li>isRandomized — whether the workout was randomly generated</li>
 *   <li>totalDurationMinutes — the estimated total duration in minutes</li>
 *   <li>assignedTo — the Person this workout is assigned to</li>
 *   <li>scheduledDate — the date this workout is scheduled for</li>
 * </ul>
 */
public class Workout {

    private static final int DEFAULT_CAPACITY = 75;

    private List<Exercise> exercises;
    private int capacity;
    private boolean isRandomized;
    private int totalDurationMinutes; 
    private Person assignedTo;
    private LocalDate scheduledDate;

    // ── Constructors ──────────────────────────────────────────────────────────

    /**
     * Constructs a Workout with the specified capacity, assigned person, and scheduled date.
     *
     * @param capacity      the maximum number of exercises allowed
     * @param assignedTo    the Person this workout is assigned to
     * @param scheduledDate the date this workout is scheduled for
     */
    public Workout(int capacity, Person assignedTo, LocalDate scheduledDate) {
        this.exercises = new ArrayList<>();
        this.capacity = capacity;
        this.assignedTo = assignedTo;
        this.scheduledDate = scheduledDate;
        this.isRandomized = false;
        this.totalDurationMinutes = 0;
    }

    /**
     * Constructs a Workout with a default capacity of 75.
     *
     * @param assignedTo    the Person this workout is assigned to
     * @param scheduledDate the date this workout is scheduled for
     */
    public Workout(Person assignedTo, LocalDate scheduledDate) {
        this(DEFAULT_CAPACITY, assignedTo, scheduledDate);
    }

    // ── Exercise Management ───────────────────────────────────────────────────

    /**
     * Adds an exercise to the workout if capacity has not been reached.
     *
     * @param e the Exercise to add
     * @return true if successfully added, false if the workout is full
     */
    public boolean addExercise(Exercise e) {
        if (exercises.size() < capacity) {
            exercises.add(e);
            recalculateDuration();
            return true;
        }
        return false;
    }

    /**
     * Removes the specified exercise from the workout if it exists.
     *
     * @param e the Exercise to remove
     * @return true if removed, false if not found
     */
    public boolean removeExercise(Exercise e) {
        boolean removed = exercises.remove(e);
        if (removed) {
            recalculateDuration();
        }
        return removed;
    }

    /**
     * Returns the exercise at the specified index.
     *
     * @param i the index of the exercise
     * @return the Exercise at index i
     */
    public Exercise get(int i) {
        return exercises.get(i);
    }

    /**
     * Checks whether the specified exercise is already in this workout.
     *
     * @param e the Exercise to search for
     * @return true if found, false otherwise
     */
    public boolean contains(Exercise e) {
        return exercises.contains(e);
    }

    /**
     * Checks whether the workout has room for at least one more exercise.
     *
     * @return true if space is available, false if at capacity
     */
    public boolean hasRemainingSlot() {
        return exercises.size() < capacity;
    }

    /**
     * Randomizes the order of exercises in this workout
     * and marks it as randomized.
     */
    public void randomize() {
        Collections.shuffle(exercises);
        this.isRandomized = true;
    }

    /** 
     * Recalculates the total duration of the workout in minutes
     * based on the duration of each exercise. Helper Method.
     */
    private void recalculateDuration() {
        int total = 0;
        for (Exercise e : exercises) {
            total += e.getDurationSeconds().getSeconds();
        }
        this.totalDurationMinutes = total;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    /** @return the list of exercises in this workout */
    public List<Exercise> getExercises() { return exercises; }

    /** @return the maximum number of exercises allowed */
    public int getCapacity() { return capacity; }

    /** @return the current number of exercises in the workout */
    public int getSize() { return exercises.size(); }

    /** @return true if this workout was randomly generated */
    public boolean isRandomized() { return isRandomized; }

    /** @return the estimated total duration in minutes */
    public int getTotalDurationMinutes() { return totalDurationMinutes; }

    /** @return the Person this workout is assigned to */
    public Person getAssignedTo() { return assignedTo; }

    /** @return the scheduled date of this workout */
    public LocalDate getScheduledDate() { return scheduledDate; }

    // ── Setters ───────────────────────────────────────────────────────────────

    /** @param capacity the new maximum capacity */
    public void setCapacity(int capacity) { this.capacity = capacity; }

    /** @param isRandomized whether this workout is randomized */
    public void setRandomized(boolean isRandomized) { this.isRandomized = isRandomized; }

    /** @param assignedTo the Person to assign this workout to */
    public void setAssignedTo(Person assignedTo) { this.assignedTo = assignedTo; }

    /** @param scheduledDate the new scheduled date */
    public void setScheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; }

    // ── toString ──────────────────────────────────────────────────────────────

    /**
     * Returns a string representation of the workout including the assigned person,
     * scheduled date, duration, and all exercises.
     *
     * @return a formatted string representation of the workout
     */
    @Override
    public String toString() {
    	int mins = totalDurationMinutes / 60;
    	int secs = totalDurationMinutes % 60;
        StringBuilder sb = new StringBuilder();
        sb.append("Assigned to: ").append(assignedTo.getfirstName())
          .append(" ").append(assignedTo.getlastName()).append("\n")
          .append("Scheduled: ").append(scheduledDate).append("\n")
          .append("Duration: ").append(mins).append("m ").append(secs).append("s\n")
          .append("Randomized: ").append(isRandomized).append("\n")
          .append("Exercises:\n");

        if (exercises.isEmpty()) {
            sb.append("  No exercises added yet.");
        } else {
            for (int i = 0; i < exercises.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(exercises.get(i)).append("\n");
            }
        }
        return sb.toString().trim();
    }
}