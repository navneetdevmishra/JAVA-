import java.util.Scanner;
class traungledxc {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the  traingle  1,2,3angle");
            int angle1=sc.nextInt();
             int angle2=sc.nextInt();
              int angle3=sc.nextInt();
              if(angle1+angle2 + angle3==180){
                  System.out.println("this is proper traingle ");
                  
              }else{
                  System.out.println("this is  npot traingle");
              }
        }
    }
}