import java.util.*;

class Student {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override 
    public String toString(){
        return roll + " " + name + " " + marks;
    }    
}

public class HashMap_demo2 {
    public static void main(String[] args) {
        Student s1 = new Student(11, "Pankaj", 47.3);
        Student s2 = new Student(12, "Sagar", 49.3);
        Student s3 = new Student(13, "Vaibhav", 50.3);
        Student s4 = new Student(14, "pranav", 43.12);

        HashMap hm = new HashMap<>();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        hm.put(4,s4);

        System.out.println();
        System.out.println(hm);
        
        System.out.println("Keys......");
        Set res1 = hm.keySet();
        Iterator itr1 = res1.iterator();
        while(itr1.hasNext()){
            System.out.println(itr1.next());
        }
        System.out.println("Values.......");
        Collection res2 = hm.values();
        Iterator itr2 = res2.iterator();
        


        while(itr2.hasNext()){
            System.out.println(itr2.next());
        }

        System.out.println("Key_values......");  

        Set res3 = hm.entrySet();
        Iterator itr3 = res3.iterator();
        while(itr3.hasNext()){

        System.out.println(itr3.next());
        }
        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(2));
        System.out.println(hm.containsKey(10));
        System.out.println(hm.get(10));
        }
    }

   

