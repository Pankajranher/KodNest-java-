import java.util.*;

public class HashMap_demo3 {
    public static void main(String[] args) {
        HashMap<Integer, String> hs = new HashMap<>();
        hs.put(1, "Anu");
        hs.put(2, "pallavi");
        hs.put(3, "Sakshi");
        hs.put(4, "Chaitan");

        System.out.println(hs);
        System.out.println("Adv_for loop");
        for(Map.Entry<Integer, String> entry: hs.entrySet()){
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
