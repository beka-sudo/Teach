package library;

public class Librarian {
    private String name;
    private int experienceYears;
    private double salary;
    private boolean onDuty;

    public Librarian() {
        this.name = "Unknown";
        this.experienceYears = 0;
        this.salary = 0;
        this.onDuty = false;
    }

    public Librarian(String name, int experienceYears, double salary, boolean onDuty) {
        this.name = name;
        setExperienceYears(experienceYears);
        setSalary(salary);
        this.onDuty = onDuty;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) {
        if (experienceYears >= 0) {
            this.experienceYears = experienceYears;
        } else {
            this.experienceYears = 0;
        }
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    public boolean isOnDuty() { return onDuty; }
    public void setOnDuty(boolean onDuty) { this.onDuty = onDuty; }

    // returns a value based on attributes
    public double getYearlySalary() {
        return salary * 12;
    }

    // changes the state: only a librarian on duty can serve readers
    public void startShift() {
        onDuty = true;
    }

    // changes the state
    public void raiseSalary(double percent) {
        if (percent > 0) {
            salary = salary + salary * percent / 100;
        }
    }

    public String getInfo() {
        return name + ", experience " + experienceYears + " years, salary $" + salary + ", on duty: " + onDuty;
    }
}