
import java.util.*;
public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> Ihm = new LinkedHashMap();
        Ihm.put(30, "Ravi");
        Ihm.put(10, "Kiran");
        Ihm.put(20, "Anu");
        // insertion order
        System.out.println(Ihm);
        System.out.println("Adv_for loop");
        for(Map.Entry<Integer, String> entry : Ihm.entrySet()){
            System.out.println(entry.getKey()+"="+entry.getValue());
        }
    }
}