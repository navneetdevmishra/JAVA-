import java .util.Scanner;
class trainglr {
    public static void main (String[]args){
        Scanner sc =new Scanner(System.in);
      System.out.println("three number find");
       int angle1=sc.nextInt();
       System.out.println("enter the angle 1");
        int angle2=sc.nextInt();
         int angle3=sc.nextInt();
   if(angle1 + angle2 + angle3 == 180){
       System.out.println("this is traingle ");
   }else{
       System.out.println("this is not traingle");
   }
       
    sc.close();
    }
}
