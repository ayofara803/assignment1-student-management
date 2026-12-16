public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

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

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Credits cannot be negative.");
            return;
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            System.out.println("Cannot add negative credits.");
            return;
        }
        credits = credits + c;
    }

    public void updateGPA(double newGPA) {
        if (newGPA < 0.0 || newGPA > 4.0) {
            System.out.println("GPA must be between 0.0 and 4.0");
            return;
        }
        gpa = newGPA;
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Major: " + major + ", GPA: " + gpa + ", Credits: " + credits;
    }
}
