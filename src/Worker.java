public class Worker extends Person {
    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String id, String title, int yob, double hourlyPayRate) {
        super(firstName, lastName, id, title, yob);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate() { return hourlyPayRate; }
    public void setHourlyPayRate(double hourlyPayRate) { this.hourlyPayRate = hourlyPayRate; }

    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        } else {
            double overtimeHours = hoursWorked - 40;
            return (40 * hourlyPayRate) + (overtimeHours * hourlyPayRate * 1.5);
        }
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);
        double regularPay = regularHours * hourlyPayRate;
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;
        double totalPay = regularPay + overtimePay;

        System.out.println(getFirstName() + " " + getLastName() +
                " worked " + hoursWorked + " hours. Regular Pay: $" + regularPay +
                " Overtime Pay: $" + overtimePay + " Total: $" + totalPay);
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + hourlyPayRate;
    }

    @Override
    public String toXML() {
        return "<Worker>" + super.toXML() + "<HourlyPayRate>" + hourlyPayRate + "</HourlyPayRate></Worker>";
    }

    @Override
    public String toJSON() {
        return "{ \"Person\":" + super.toJSON() + ", \"hourlyPayRate\":" + hourlyPayRate + " }";
    }
}