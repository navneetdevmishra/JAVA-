import java.util.Scanner;


class bill {
    public static void main(String[] args) {
        try (Scanner sc=new Scanner(System.in)) {
            System.out.println("enter the  electtricity  bill in unit ");
            int n=sc.nextInt();
            if(n<=100){
                System.out.println("the bill is 1 rupess");
                
            }else if(n<=100||n<=200){
                System.out.println("your bill is 2 rupess");
            }else if(n>200){
                System.out.println("your bill is  5 rupess");
            }else{
                System.out.println("the bill is hight");
            }
        }
       
    }
}