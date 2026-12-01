import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

class SortByName implements Comparator<Student> {
    public int compare(Student a, Student b) {
        // Compare student names alphabetically
        return a.name.compareTo(b.name);
    }
}

public class Sort_student_by_using_a_comparator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            students.add(new Student(sc.next(), sc.nextInt()));
        }

        // Sort using SortByName comparator
        Collections.sort(students, new SortByName());

        // Print sorted student records
        for (Student s : students) {
            System.out.println(s.name + " " + s.marks);
        }

        sc.close();
    }
}
