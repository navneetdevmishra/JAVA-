import java.util.Scanner;

class oddevennnum {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int n =sc.nextInt();
       int sum=0;
       for(int i=1;i<=n;i++ ){
           sum=sum+i;
       }
       System.out.println("print the sum"+sum);
       if(sum %2==0){
           System.out.println("this is even number");
       }else{
           System.out.println("this ie  odd number");
       }
       sc.close();
    }
}