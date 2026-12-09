import java.util.Arrays;
public class WorkoutRoutine {
    private String routineId;
    private String routineName;   
    private String targetFocus;
    private Exercise[] exercises;
    private int exerciseCount;

    public WorkoutRoutine(String routineId, String routineName, String targetFocus) {
        this.routineId = routineId;
        this.routineName = routineName;
        this.targetFocus = targetFocus;
        this.exercises = new Exercise[15]; // Initial capacity for exercises
        this.exerciseCount = 0;
    }
    public boolean addExercise(Exercise e) {
        if (e == null) 
            return false;
        if (exerciseCount>=15)
        return false;
        for (int i = 0; i < exerciseCount; i++) {
            if (exercises[i]==e)
                return false; // Exercise with the same ID already exists
            }
            exercises[exerciseCount] = e;
            exerciseCount++;
            return true;
        }
        public boolean removeExercise(Exercise e) {
            for (int i = 0; i < exerciseCount; i++) {
                if (exercises[i]==e) {
                    
                    for (int j = i; j < exerciseCount - 1; j++) {
                        exercises[j] = exercises[j + 1];
                    }
                    exercises[exerciseCount - 1] = null; // Clear the last element
                    exerciseCount--;
                    return true;
                }
            }
            return false; // Exercise not found
        }
        public Exercise[] getExercises() {
            return Arrays.copyOf(exercises, exerciseCount);
        }
        public String getRoutineSummary() {
            StringBuilder sb = new StringBuilder();
            sb.append("Routine: ").append(routineName).append(" | Focuss: ").append(targetFocus).append("\n");
            for (int i = 0; i < exerciseCount; i++) {
                sb.append("- ").append(exercises[i].getDetails()).append("\n");
            }
            return sb.toString();
        }
        public String getRoutineId() {
            return routineId;
        }
        public String getRoutineName() {
            return routineName;
        }
        public String getTargetFocus() {
            return targetFocus;
        }
    }


