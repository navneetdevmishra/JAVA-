import java.util.Scanner;

class fact {
    public static void main(String[] args) {
      try(Scanner sc=new Scanner(System.in)){
        int n=sc.nextInt();
        System.out.println("enter the number");
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
            System.out.println("factorialis"+fact);
        }
      }
    }
}