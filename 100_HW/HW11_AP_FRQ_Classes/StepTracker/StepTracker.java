class StepTracker {
    int minStepsConsideredActive;
    int activeDays;
    int totalSteps;
    int days;
    
    public StepTracker(int minStepsConsideredActive) {
        this.minStepsConsideredActive = minStepsConsideredActive;
        this.activeDays = 0;
    }
    
    public void addDailySteps(int steps) {
        if (steps >= minStepsConsideredActive) {
            this.activeDays++;
        }
        totalSteps += steps;
        days++;
    }
    public int activeDays() {
        return activeDays;
    }
    public int averageSteps() {
        return totalSteps / days;
    }
}