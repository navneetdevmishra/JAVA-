import java.util.Scanner;
class fibnum{ 
    public static void main(String[] args) {
 try(Scanner sc=new Scanner(System.in)) {
 int n=sc.nextInt();
 int a=0;int b=1;
 for(int i=1;i<n;i++){
 System.out.println(""+a);
 int next=a+b;
 a=b;
 b=next;}
 }
    }
}