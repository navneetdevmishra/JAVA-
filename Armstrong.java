

class Armstrong {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers from 1 to 1000:");
        for(int i=1;i<=1000;i++){
            int temp=i;
            int sum=0;
            for(;temp>0;temp =temp/10){
                int digit= temp%10;
                sum=sum+(digit*digit*digit);
                
            }
            if(sum==i){
                System.out.println(i);
            }
        }
        
    }
}