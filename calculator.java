import java.util.*;

public class calculator {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the expression (e.g., 3a4 for addition, 5s2 for subtraction):");
            String s = sc.next();
            int i, len = s.length();
            char op = '0';
            int index = 0;

            for (i = 0; i < len; i++) {
                if (Character.isLetter(s.charAt(i))) {
                    index = s.indexOf(s.charAt(i));
                    op = s.charAt(i);
                }
            }

            int n1 = Integer.parseInt(s.substring(0, index));
            int n2 = Integer.parseInt(s.substring(index + 1, len));

            String result = switch (Character.toLowerCase(op)) {
                case 'a' -> String.valueOf(n1 + n2);
                case 's' -> String.valueOf(n1 - n2);
                case 'm' -> String.valueOf(n1 * n2);
                case 'd' -> String.valueOf(n1 / n2);
                default -> "Invalid";
            };
            System.out.print(result);
        }
    }
}
