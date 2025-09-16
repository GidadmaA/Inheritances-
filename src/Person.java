import java.util.Calendar;

public class Person {
    private String firstName;
    private String lastName;
    private String ID;
    private String title;
    private int YOB;
    public static final int MIN_YOB = 1940;
    public static final int MAX_YOB = 2010;

    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;

        if (YOB < MIN_YOB || YOB > MAX_YOB) {
            System.out.println("Invalid YOB, setting to 2000 by default.");
            this.YOB = 2000;
        } else {
            this.YOB = YOB;
        }
    }

    public Person(String firstName, String lastName, String ID, int YOB) {
        this(firstName, lastName, ID, "", YOB);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }

    public String fullName() {
        return firstName + " " + lastName;
    }

    public String formalName() {
        if (title.isEmpty()) {
            return fullName();
        }
        return title + " " + fullName();
    }

    public String getAge() {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return Integer.toString(year - YOB);
    }

    public String getAge(int year) {
        return Integer.toString(year - YOB);
    }

    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    public String toJSON() {
        return "{ \"firstName\":\"" + firstName + "\", " +
                "\"lastName\":\"" + lastName + "\", " +
                "\"ID\":\"" + ID + "\", " +
                "\"title\":\"" + title + "\", " +
                "\"YOB\":" + YOB + " }";
    }

    public String toXML() {
        return "<Person>" +
                "<FirstName>" + firstName + "</FirstName>" +
                "<LastName>" + lastName + "</LastName>" +
                "<ID>" + ID + "</ID>" +
                "<Title>" + title + "</Title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    @Override
    public String toString() {
        return formalName() + " (" + ID + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return this.ID.equals(other.ID);
    }

    @Override
    public int hashCode() {
        return ID.hashCode();
    }
}