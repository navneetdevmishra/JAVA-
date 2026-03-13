import java .util.Scanner;
class greater{
    public static void main (String[]args){
        Scanner sc =new Scanner(System.in);
      System.out.println("largest three number find");
       int n=sc.nextInt();
        int n1=sc.nextInt();
         int n2=sc.nextInt();
    if(n>n1&&n<n2){
        System.out.println("n is the grater number ");
    }else if(n1<n2&&n1<n){
        System.out.println("n1 is greater number that isuused ");
    }else{
        System.out.println("n2 is greater that all number");
    }
       
    sc.close();
    }
}
