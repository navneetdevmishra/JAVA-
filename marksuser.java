import java.util.Scanner;

class marksuser {
public static void main(String[] args) {
   try(Scanner sc=new Scanner(System.in)){
       System.out.println("enter the marks to the user");
       int ma=sc.nextInt();
       if(ma<60){
           System.out.println("you have grade d");
   }else if(ma<70){
       System.out.println("your have grade c");
   }else if(ma<80){
       System.out.println("you canget grade b");
   }else{
       System.out.println("you arae lower marks");
   }
   }
}
}