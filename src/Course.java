public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size < 0) {
            System.out.println("Size cannot be negative.");
            size = 0;
        }
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid index: " + index);
            return;
        }
        if (s == null) {
            System.out.println("Student cannot be empty.");
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    @Override
    public String toString() {
        String result = "Course: " + courseName + ", Instructor: " + instructor;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result = result + "\n  " + students[i];
            }
        }
        return result;
    }
}
