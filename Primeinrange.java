
import java.util.*;
class Primeinrange {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Prime number within a given range\n");
    System.out.print("Enter first number: ");
    int n1 = in.nextInt();
    System.out.print("Enter second number: ");
    int n2 = in.nextInt();
    for(int i=n1;i<=n2;i++){
        if(isprime(i)){
            System.out.print(i+" ");
        }
    }
}

public static boolean isprime(int n){
    if(n<0) return false;
    if(n==2) return true;
    for(int i=2;i<n;i++){
        if(n%i==0)
            return false;
    }
    return true;
} 
}