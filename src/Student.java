// Stores one student's data and validates any changes to it
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    // A new student starts with no GPA score or credits
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    // Setters reject empty text
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            System.out.println("ID cannot be empty.");
            return;
        }
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.isBlank()) {
            System.out.println("Major cannot be empty.");
            return;
        }
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    // Reuses updateGPA so the same check applies
    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    // Replaces the total, which cannot be negative
    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Credits cannot be negative.");
            return;
        }
        this.credits = credits;
    }

    // Adds to the current total
    public void addCredits(int c) {
        if (c < 0) {
            System.out.println("Cannot add negative credits.");
            return;
        }
        credits = credits + c;
    }

    // GPA must be between 0.0 and 4.0
    public void updateGPA(double newGPA) {
        if (newGPA < 0.0 || newGPA > 4.0) {
            System.out.println("GPA must be between 0.0 and 4.0");
            return;
        }
        gpa = newGPA;
    }

    // Honors requires a GPA of at least 3.5
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Major: " + major + ", GPA: " + gpa + ", Credits: " + credits;
    }
}
