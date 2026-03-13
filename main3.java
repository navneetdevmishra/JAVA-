 import java .util.Scanner;
class main3 {
    public static void main (String[]args){
        Scanner sc =new Scanner(System.in);
       System.out.println("enter the number postive  thta you can check");
       int n=sc.nextInt();
     if(n>0){
         System.out.println("thsis is postive number ");
         
     }else if(n<0){
         System.out.println("this is negative number ");
     }else{
         System.out.println("this is zero");
     }
       
    sc.close();
    }
}

