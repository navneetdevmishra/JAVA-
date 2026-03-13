public class Primenumber {
    public static void main (String[]args){
        int num =7;
        int count =0;
        for(int i=1;i<=num/2;i++){
            if(num%i==0){
                count++;
            }
            if(count==2){
                System.out.println("prime number");
            }
            else{
                System.out.println("not a prime number");
            }
        }

    }
}
// second method that is can be used


// class Main {
//     public static void main(String[] args) {
//        int n =17;
//        boolean isprime=true;
//        if(n<=1){
//                isprime=false;
//        }else{
//            for(int i=2;i<=n/2;i++){
//                isprime= false;
//            }
//            if(isprime)
//            System.out.println("this is prime number");
//            else
//            System.out.println("is nnot prime number");
//        }
//     }
// }