
import java.util.*;
class prime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int m = in.nextInt();
        int n = in.nextInt();
        System.out.print(prime(m));
        
    }
    public static int prime(int n){
        int count =0;
        for(int i=2;i<=n;i++){
            if(n%i==0){
                count++;
            }
        if(count<=2){
            return i;
            }
        }
        return -1; // Return -1 if no prime number is found
    }
}

