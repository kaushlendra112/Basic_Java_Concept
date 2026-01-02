import java.util.Scanner;

public class fibo {
    public static void fib(int a,int b,int n){
        if(n == 0) return;
        int c = a+b;
        System.out.print(c + " ");
        fib(b,c,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num of terms : ");
        int n = sc.nextInt();

        System.out.print(0 + " " + 1 + " ");
        fib(0,1,n-2);
        System.out.println();
    }
}
