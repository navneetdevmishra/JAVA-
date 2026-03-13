import java.util.Scanner;
class pannumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int original=n;
        int rev=0;
            for (; n > 0; n = n / 10){
            int digit=n%10;
            rev=rev*10+digit;
        }
        if(original==rev){
            System.out.println("this is palindrome number");
        }else{
            System.out.println("this is not a palindrome number");
        }
        sc.close();
    }
}