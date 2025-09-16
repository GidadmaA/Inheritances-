public class SalaryWorker extends Worker {
    private double annualSalary;

    // Constructor uses super()
    public SalaryWorker(String firstName, String lastName, String id, String title, int yob, double annualSalary) {
        super(firstName, lastName, id, title, yob, 0.0); // hourly rate is not needed
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() { return annualSalary; }
    public void setAnnualSalary(double annualSalary) { this.annualSalary = annualSalary; }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52;
    }
    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weeklyPay = calculateWeeklyPay(hoursWorked);
        System.out.println(getFirstName() + " " + getLastName() +
                " earns a salary. Weekly Pay: $" + weeklyPay + " (Annual: $" + annualSalary + ")");
    }
    @Override
    public String toCSV() {
        return super.toCSV() + "," + annualSalary;
    }

    @Override
    public String toXML() {
        return "<SalaryWorker>" + super.toXML() + "<AnnualSalary>" + annualSalary + "</AnnualSalary></SalaryWorker>";
    }

    @Override
    public String toJSON() {
        return "{ \"Worker\":" + super.toJSON() + ", \"annualSalary\":" + annualSalary + " }";
    }
}