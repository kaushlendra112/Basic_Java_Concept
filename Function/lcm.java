import java.util.*;

public class lcm {
    public static int lowestCommonMultiple(int a,int b){
        int ans = Math.max(a, b);
        while(true){
            if(ans%a == 0 && ans%b == 0){
                break;
            }
            ans++;
        }
        return ans;
    }

    //Other method
    public static int EculidGCD(int a,int b){
        while(a != 0 && b != 0){
            if(a>b) a = a%b;
            else b = b%a;
        }
        if(a != 0) return a;
        else return b;
    }
    public static int findLCM(int a,int b){
        return (a*b)/EculidGCD(a,b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Two Number : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int Lcm = findLCM(a,b);
        System.out.println("LCM of these number is : " + Lcm);
    }
}
