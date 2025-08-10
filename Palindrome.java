import java.util.*;
class Palindrome {
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        isPalindrome(a);
    }
    public static boolean isPalindrome(int x) {
        int rev = 1;
        while(x>0){
            int l = x%10;
            rev = (rev*10)+l;
            x/=2;
        }
        if(rev==x){
        System.out.print(rev);
        return true;
        }
        else{
            return false;
        }
    }

}
