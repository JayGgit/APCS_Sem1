public class Schedule{
    private Appointment[][] sched;

    /**
     * Returns the index of a column containing  the fewest occurences
     * of the status indicated by the parameter target
     * Preconditions: sched is not null and no elements of sched are null.
     *                sched has at least one row and at least one column.
     */
    public int columnWithFewest(String target){
        /* to be implemented */
        int columns = sched[0].length;
        int currentLowest = -1;
        int currentLowestColumn = -1;
        
        for (int i = 0; i < columns; i++) {
            int currentTimes = 0;
            for (int j = 0; j < sched.length; j++) {
                if (sched[j][i].equals(target)) {
                    currentTimes++;
                }
            }
            if (currentLowest == -1) {
                currentLowest = currentTimes;
                currentLowestColumn = i;
            }
            if (currentTimes < currentLowest) {
                currentLowest = currentTimes;
                currentLowestColumn = i;
            }
        }
        
        return currentLowestColumn;
    }

    /* There may be instance variables, constructors, and methods
        that are not shown */
}