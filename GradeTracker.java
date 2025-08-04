import java.util.*;

class Student {
    private String id;
    private String name;
    private Map<String, Double> grades;

    // Constructor to create student with id and name
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        grades = new HashMap<>();
    }

    // Add or update a grade
    public void addGrade(String course, double grade) {
        grades.put(course, grade);
        System.out.println("Grade saved!");
    }

    // Display all grades
    public void showGrades() {
        if (grades.isEmpty()) {
            System.out.println("No grades yet.");
        } else {
            System.out.println("Grades for " + name + ":");
            for (String course : grades.keySet()) {
                double grade = grades.get(course);
                System.out.println(course + " : " + grade);
            }
        }
    }

    // Calculate average grade
    public double getAverage() {
        if (grades.isEmpty()) return 0.0;

        double sum = 0;
        for (String course : grades.keySet()) {
            sum += grades.get(course);
        }
        return sum / grades.size();
    }

    public String getName() {
        return name;
    }
}

public class GradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Student> students = new HashMap<>();

        while (true) {
            System.out.println("\n--- Grade Tracker Menu ---");
            System.out.println("1. Add student");
            System.out.println("2. Add/edit grade");
            System.out.println("3. Show grades");
            System.out.println("4. Show average");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // remove newline

            if (choice == 1) {
                System.out.print("Enter student ID: ");
                String id = sc.nextLine();
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                students.put(id, new Student(id, name));
                System.out.println("Student added.");
            }
            else if (choice == 2) {
                System.out.print("Enter student ID: ");
                String id = sc.nextLine();
                Student s = students.get(id);
                if (s != null) {
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter grade: ");
                    double grade = sc.nextDouble();
                    sc.nextLine(); // remove newline
                    s.addGrade(course, grade);
                } else {
                    System.out.println("Student not found.");
                }
            }
            else if (choice == 3) {
                System.out.print("Enter student ID: ");
                String id = sc.nextLine();
                Student s = students.get(id);
                if (s != null) {
                    s.showGrades();
                } else {
                    System.out.println("Student not found.");
                }
            }
            else if (choice == 4) {
                System.out.print("Enter student ID: ");
                String id = sc.nextLine();
                Student s = students.get(id);
                if (s != null) {
                    double avg = s.getAverage();
                    System.out.printf("Average grade for %s: %.2f%n", s.getName(), avg);
                } else {
                    System.out.println("Student not found.");
                }
            }
            else if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }
            else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}
