import java.util.Scanner;
class Main2{
    public static void main (String[]args){
        Scanner sc =new Scanner(System.in);
       System.out.println("enter the number  thta you can check");
       int n=sc.nextInt();
       if(n%2==0){
           System.out.println("this is even number ");
           
       }else{
           System.out.println("this is oddd number");
       }
       
    sc.close();
    }
}

