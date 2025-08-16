
    import java.util.*;
public class primee {

    public static boolean isprime(int n){
        
        if(n%2==0){
            return true;
        }
        
        boolean isprime=true;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                isprime=false;
                break;
            }
        }
        return isprime;
    }
    public static void primeinrange(int n){
        for(int i=2;i<=n;i++){
            if(isprime(i)){
                System.out.println(i+ " ");
            }

            
        }
        System.out.println();
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(isprime(n)){
            System.out.println("number is prime");
        }
        else{
            System.out.println("Number is not prime ");

        }
        primeinrange(23);

    }
    
}