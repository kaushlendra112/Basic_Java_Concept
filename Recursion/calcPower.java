public class calcPower {
    public static int calcPower(int a,int b){
        if(a == 0) return 0;
        if(b == 0) return 1;

        if(b%2 == 0) return calcPower(a, b/2)*calcPower(a, b/2);
        else return calcPower(a, b/2)*calcPower(a, b/2)*a;
    }
    public static void main(String[] args) {
        int a = 5; int b = 2;
        int ans = calcPower(a,b);
        System.out.println(ans);
    }
}
