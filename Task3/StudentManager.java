package Task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class StudentManager {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        // Add some students
        students.add(new Student("01", "Phat", 8.5));
        students.add(new Student("02", "Long", 7));
        students.add(new Student("03", "Giang", 9));
        students.add(new Student("04", "Dan", 6.9));

        Scanner scanner = new Scanner(System.in);

        // 1. Display all students
        System.out.println("=== List of Students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        // 2. Search for a student by ID
        System.out.print("\nEnter student ID to search: ");
        String searchId = scanner.nextLine();
        boolean found = false;
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(searchId)) {
                System.out.println("Found: " + s);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }

        // 3. Remove a student by ID
        System.out.print("\nEnter student ID to remove: ");
        String removeId = scanner.nextLine();
        Student toRemove = null;
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(removeId)) {
                toRemove = s;
                break;
            }
        }
        if (toRemove != null) {
            students.remove(toRemove);
            System.out.println("Removed: " + toRemove);
        } else {
            System.out.println("Student not found.");
        }

        // 4. Sort by grade (descending)
        Collections.sort(students, Comparator.comparingDouble(Student::getGrade).reversed());

        System.out.println("\n=== Students sorted by grade (descending) ===");
        for (Student s : students) {
            System.out.println(s);
        }

        scanner.close();
    }
}
