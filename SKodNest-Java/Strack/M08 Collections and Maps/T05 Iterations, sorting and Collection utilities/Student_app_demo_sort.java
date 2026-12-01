import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student obj) {
        return Integer.compare(this.roll, obj.roll);
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

public class Student_app_demo_sort {
    public static void main(String[] args) {

        Student s1 = new Student(11, "Amit", 80.5);
        Student s2 = new Student(14, "Pankaj", 50.5);
        Student s3 = new Student(12, "Sagar", 60.5);
        Student s4 = new Student(13, "Vaibhav", 70.5);

        ArrayList<Student> al = new ArrayList<>();

        al.add(s1);
        al.add(s2);
        al.add(s3);
        al.add(s4);

        System.out.println("Before Sorting:");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After Sorting:");
        System.out.println(al);
    }
}
