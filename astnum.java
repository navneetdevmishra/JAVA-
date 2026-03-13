import java.util.Scanner;
class astnum { 
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
            int n =sc.nextInt();
            int ori=n;
            int sum=0;
            for(;n>0; n=n/10){
                int digit=n%10;
                sum=sum+(digit*digit*digit);
                }
            
        if(sum==ori) {
            System.out.println("this is astrom nuamber");
        }
        else {
            System.out.println("this is not a number astromology ");
        }
            sc.close();
        }
    }

