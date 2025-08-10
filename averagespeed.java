import java.util.*;
public class averagespeed {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] parts = s.split(" ");
        int i, dis = 0, time = 0;
        
        for (String part : parts) {
            String[] t = part.split("@");
            dis += Integer.parseInt(t[0]);
            time += Integer.parseInt(t[1]);
        }

        System.out.printf("%.2f", dis / (double) time);
    }
}
