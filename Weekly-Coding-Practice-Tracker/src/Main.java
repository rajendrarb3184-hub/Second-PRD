
public class Main {

    public static void main(String[] args) {

        System.out.println("WEEKLY CODING PRACTICE REPORT");

        System.out.println();

        int totalProblemAttempted = 50;
        int totalProblemSolved = 37;
        double totalPracticeHours = 15.5;
        int productiveDays = 6;
        int nonProductiveDays = 1;

        System.err.println("Total Problems Attempted: " + totalProblemAttempted);
        System.err.println("Total Problems Solved: " + totalProblemSolved);

        //Percentage of solved problems
        double percentage = (totalProblemSolved * 100.0) / totalProblemAttempted;
        System.err.println("Success Percentage: " + percentage + "%");

        System.err.println("Total Practice Hours: " + totalPracticeHours);

        //Average of solved problems
        int totaldays = productiveDays + nonProductiveDays;
        double average = totalProblemSolved / (double) totaldays;
        System.err.println("Average Problems Solved Per Day: " + average);

        System.err.println("Productive Days: " + productiveDays);
        System.err.println("Non-Productive Days: " + nonProductiveDays);

        //Chake weekly target
        if (totalProblemSolved > 35) {
            System.err.println("Weekly Target: Achieved");
        } else {
            System.err.println("Weekly Target: Not Achieved");
        }

        //Consistancy
        double practiceHoursPerDay = totalPracticeHours / totaldays;
        int problemSolvedPerDay = totalProblemSolved / totaldays;

        if (practiceHoursPerDay >= 2 && problemSolvedPerDay >= 5) {
            System.err.println("Consistancy Status: Good");
        } else {
            System.out.println("Consistancy Status: Need Improvement");
        }

    }
}
