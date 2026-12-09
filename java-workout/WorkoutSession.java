import java.time.LocalDate;
public class WorkoutSession {
    private String sessionId;
    private Exercise exercise;
    private int durationMinutes;
    private int repetitions;
    private LocalDate date;
    public WorkoutSession(String sessionId, Exercise exercise, int durationMinutes, int repetitionsCompleted, LocalDate date) {
        this.sessionId = sessionId;
        this.exercise = exercise;
        this.durationMinutes = durationMinutes < 1 ? 1 : durationMinutes;
        this.repetitionsCompleted = repetitionsCompleted < 0 ? 0 : repetitionsCompleted;
        this.date = date == null ? LocalDate.now() : date;
    }
    public WorkoutSession(String sessionId, Exercise exercise, int durationMinutes, int repetitionsCompleted) {
        this(sessionId, exercise, durationMinutes, repetitionsCompleted, LocalDate.now());
    }
    public String toString() {
        String name = exercise == null ? "No Exercise" : exercise.getName();
        return sessionId + " | " + name + " | " + durationMinutes + " mins | " + getCaloriesBurned() + " calories";

    }
    public String getSessionId() {
        return sessionId;
    }
    public Exercise getExercise() {
        return exercise;
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public int getRepetitionsCompleted() {
        return repetitionsCompleted;
    }
    public LocalDate getDate() {
        return date;
    }
}