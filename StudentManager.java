import java.util.Scanner;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

class Loader implements Runnable {
    private String task;

    public Loader(String task) {
        this.task = task;
    }

    @Override
    public void run() {
        System.out.print(task);
        try {
            for (int i = 0; i < 5; i++) {
                Thread.sleep(400);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            System.out.println("Loading interrupted!");
        }
    }
}

interface RecordActions {
    void addStudent() throws StudentNotFoundException;
}

public class StudentManager implements RecordActions {

    @Override
    public void addStudent() throws StudentNotFoundException {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Roll No: ");
            int roll = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) throw new StudentNotFoundException("Name cannot be empty");

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (email.isEmpty()) throw new StudentNotFoundException("Email cannot be empty");

            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            if (course.isEmpty()) throw new StudentNotFoundException("Course cannot be empty");

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());
            if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be 0-100");

            Thread loader = new Thread(new Loader("Processing"));
            loader.start();
            loader.join();

            String grade;
            if (marks >= 90) grade = "A";
            else if (marks >= 75) grade = "B";
            else if (marks >= 60) grade = "C";
            else grade = "D";

            System.out.println("\n--- Student Info ---");
            System.out.println("Roll No: " + roll);
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Course: " + course);
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + grade);

        } catch (NumberFormatException e) {
            System.out.println("Error: Enter numeric values only");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            System.out.println("\nDone.");
            sc.close();
        }
    }

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        try {
            sm.addStudent();
        } catch (StudentNotFoundException e) {
            System.out.println("Student not found: " + e.getMessage());
        }
    }
}
