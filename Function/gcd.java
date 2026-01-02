import java.util.*;

public class gcd {

    public static int greatestCommonDivisior(int a,int b){
        int ans = 1;
        for(int i=Math.min(a,b); i>=1; i--){
            if(a%i == 0 && b%i == 0){
                ans = i;
                break;
            }
        }
        return ans;
    }

    //Eculid Algo
    public static int Egcd(int a,int b){
        while(a != b){
            if(a > b) a = a-b;
            else b = b-a;
        }
        return a; //return b;
    }
    //Extended algo
    public static int Exgcd(int a,int b){
        while(a != 0 && b != 0){
            if(a > b) a = a%b;
            else b = b%a;
        }
        if(a != 0) return a;
        else return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two Numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int GCD = Exgcd(a,b);
        
        System.out.println("H.C.F. of these number is : " + GCD);
    }
}
