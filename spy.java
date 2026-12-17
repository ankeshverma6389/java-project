import java.util.Scanner;
class spy{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
        int sum=0,product=1,rem;
        while(n>0){
            rem=n%10;
            n=n/10;
            sum=sum+rem;
            product=product*rem;
        }
        if(sum==product){
            System.out.println("number is spy");
        }else{
            System.out.println("not");
        }
    }
}