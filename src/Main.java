import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<Course>  courses  = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    static class Student {
        private String name;
        private int id;
        private ArrayList<Course> enrolledCourses;
        private double gpa;

        public Student(String name, int id) {
            this.name = name;
            this.id   = id;
            this.enrolledCourses = new ArrayList<>();
            this.gpa = 0.0;
        }

        public String getName()  {
            return name;
        }

        public int    getId()  {
            return id;
        }

        public double getGpa() {
            return gpa;
        }
        public ArrayList<Course> getEnrolledCourses() {
            return enrolledCourses;
        }

        public void enrollCourse(Course course) {
            enrolledCourses.add(course);
        }
        public void calculateGPA() {
            double totalPoints  = 0.0;
            int    totalCredits = 0;
            for (Course course : enrolledCourses) {
                totalPoints  += course.getGrade() * course.getCredits();
                totalCredits += course.getCredits();
            }
            gpa = (totalCredits > 0) ? totalPoints / totalCredits : 0.0;
        }
    }
    static class Course {
        private String name;
        private int    credits;
        private double grade;
        private int studentId;

        public Course(int studentId, String name, int credits, double grade) {
            this.studentId = studentId;
            this.name    = name;
            this.credits = credits;
            this.grade   = grade;
        }

        public String getName()    { return name; }
        public int    getCredits() { return credits; }
        public double getGrade()   { return grade; }
    }

    public static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.next();
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        students.add(new Student(name, id));
        System.out.println("Student added successfully.");
    }

    public static void addCourse() {
        System.out.print("Enter student ID to enroll in course: ");
        int studentId = sc.nextInt();
        Student stud = null;
        for (Student student : students) {
            if (student.getId() == studentId) {
                stud = student;
                break;
            }
        }
        if (stud == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter course name: ");
        String name = sc.next();
        System.out.print("Enter credits: ");
        int credits = sc.nextInt();
        System.out.print("Enter grade (0.0 - 4.0): ");
        double grade = sc.nextDouble();
        stud.enrollCourse(new Course(studentId, name, credits, grade));
        System.out.println("Course added successfully.");
        stud.calculateGPA();
    }

    public static void enrollStudentInCourse() {
        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        System.out.print("Enter course name: ");
        String courseName = sc.next();

        Student foundStudent = null;
        Course  foundCourse  = null;

        for (Student s : students) {
            if (s.getId() == studentId) { foundStudent = s; break; }
        }
        for (Course c : courses) {
            if (c.getName().equals(courseName)) { foundCourse = c; break; }
        }

        if (foundStudent == null) {
            System.out.println("Student not found."); return;
        }
        if (foundCourse  == null) {
            System.out.println("Course not found.");  return;
        }
        foundStudent.enrollCourse(foundCourse);
        System.out.println(foundStudent.getName() + " enrolled in " + foundCourse.getName() + " successfully.");
    }

    public static void calculateGPA() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        for (Student student : students) {
            if (student.getId() == id) {
                student.calculateGPA();
                System.out.printf("GPA for %s: %.2f%n", student.getName(), student.getGpa());
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void removeStudent() {
        System.out.print("Enter student ID to remove: ");
        int id = sc.nextInt();
        boolean removed = students.removeIf(s -> s.getId() == id);
        System.out.println(removed ? "Student removed successfully." : "Student not found.");
    }

    public static void removeCourse() {
        System.out.print("Enter course name to remove: ");
        String name = sc.next();
        boolean removed = courses.removeIf(c -> c.getName().equals(name));
        System.out.println(removed ? "Course removed successfully." : "Course not found.");
    }

    public static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        int id = sc.nextInt();
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Found -> Name: " + student.getName()
                        + " | ID: " + student.getId()
                        + " | GPA: " + String.format("%.2f", student.getGpa()));
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void showCourseGrades() {
        System.out.print("Enter course name: ");
        String name = sc.next();
        for (Course course : courses) {
            if (course.getName().equals(name)) {
                System.out.printf("Course: %s | Credits: %d | Grade: %.2f%n",
                        course.getName(), course.getCredits(), course.getGrade());
                return;
            }
        }
        System.out.println("Course not found.");
    }

    public static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        System.out.println("=== All Students ===");
        for (Student student : students) {
            System.out.printf("Name: %-20s | ID: %5d | GPA: %.2f%n",
                    student.getName(), student.getId(), student.getGpa());
        }
    }

    public static void displayStudentInfo() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("=== Student Info ===");
                System.out.println("Name : " + student.getName());
                System.out.println("ID   : " + student.getId());
                System.out.printf( "GPA  : %.2f%n", student.getGpa());
                System.out.println("Enrolled Courses:");
                if (student.getEnrolledCourses().isEmpty()) {
                    System.out.println("  (none)");
                } else {
                    for (Course c : student.getEnrolledCourses()) {
                        System.out.printf("  - %s (Credits: %d, Grade: %.2f)%n",
                                c.getName(), c.getCredits(), c.getGrade());
                    }
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== University Management System ===");
            System.out.println(" 1.  Add Student");
            System.out.println(" 2.  Add Course");
            System.out.println(" 3.  Calculate GPA");
            System.out.println(" 4.  Remove Student");
            System.out.println(" 5.  Remove Course");
            System.out.println(" 6.  Search Student");
            System.out.println(" 7.  Display All Students");
            System.out.println(" 8.  Display Student Info");
            System.out.println(" 9.  Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:  addStudent();            break;
                case 2:  addCourse();             break;
                case 3 :  calculateGPA();          break;
                case 4:  removeStudent();         break;
                case 5:  removeCourse();          break;
                case 6:  searchStudent();         break;
                case 7:  displayAllStudents();    break;
                case 8:  displayStudentInfo();    break;
                case 9:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}