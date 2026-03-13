import java.util.Scanner;

class question3 {
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       String s = sc.next();
       char ch = s.charAt(0);
       if(ch >= 'A' && ch <= 'Z'){
           System.out.println("this is upper case");
       }else if(ch>='a'&& ch<='z'){
           System.out.println("this is the lower caste");
       }else if(ch >= '0' && ch <= '9'){
           System.out.println("this is a digit ");
       }else{
           System.out.println("this is  Spicial char@");
       }
       sc.close();
    }
}