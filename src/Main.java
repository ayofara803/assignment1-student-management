public class Main {

    public static void main(String[] args) {
        Student[] students = {
                new Student("Aruzhan Sadykova", "S001", "Computer Science"),
                new Student("Daniyar Akhmetov", "S002", "Software Engineering"),
                new Student("Madina Omarova", "S003", "Cybersecurity"),
                new Student("Timur Kenzhebekov", "S004", "Big Data Analysis"),
                new Student("Aigerim Nurlanova", "S005", "IT Management")
        };

        double[] gpas = {3.8, 3.2, 3.6, 2.9, 3.5};
        int[] credits = {30, 45, 60, 25, 50};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }

        System.out.println("=== All students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        Course course = new Course("Object-Oriented Programming", "Dr. Smith", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(course);
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest-credit student: " + course.highestCreditStudent());

        System.out.println("\n=== Array Processing ===");
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: "+ totalCredits(students));

        System.out.println("\n=== Error Handling ===");
        students[0].updateGPA(5.0);
        students[0].addCredits(-10);
        students[0].setMajor("");
        course.addStudent(students[0], 10);
    }

    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
