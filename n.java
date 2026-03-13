import java.util.Scanner;
class n{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("print the 6 table");
        for(int i=n;i<50;i++){
       System.out.println(n + " x " + i + " = " + (n * i));
            
        }
        sc.close();
    }
}