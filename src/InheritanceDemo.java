import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();

        workers.add(new Worker("John", "Smith", "W001", "Mr.", 1990, 20.0));
        workers.add(new Worker("Mary", "Johnson", "W002", "Ms.", 1985, 25.0));
        workers.add(new Worker("Alex", "Brown", "W003", "Mr.", 1995, 30.0));

        workers.add(new SalaryWorker("Sara", "Miller", "S001", "Dr.", 1980, 52000));
        workers.add(new SalaryWorker("Tom", "Wilson", "S002", "Mr.", 1975, 78000));
        workers.add(new SalaryWorker("Emma", "Davis", "S003", "Ms.", 1992, 104000));

        double[] weeklyHours = {40, 50, 40};

        for (int week = 0; week < weeklyHours.length; week++) {
            System.out.println("=== Week " + (week + 1) + " (" + weeklyHours[week] + " hrs) ===");
            for (Worker w : workers) {
                w.displayWeeklyPay(weeklyHours[week]);
            }
            System.out.println();
        }
    }
}