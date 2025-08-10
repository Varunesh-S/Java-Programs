
import java.util.*;
public class HMap {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
       HashMap<String, Integer> ar = new HashMap<>();
       ar.put("A",1);
       ar.put("B",2);
       ar.put("C",3);
       System.out.println(ar);
       System.out.println(ar.get("A"));
       System.out.println(ar.get("B"));
       System.out.println(ar.get("C"));
       System.out.println(ar.containsKey("C"));
       System.out.println(ar.containsKey("D"));
       System.out.println(ar.containsValue(1));
       ar.remove("A");
       System.out.println(ar);

    }
}
