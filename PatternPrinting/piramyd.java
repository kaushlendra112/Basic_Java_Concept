public class piramyd {
    public static void main(String[] args) {
        int n = 5;

        for(int i=1; i<=n; i++){
            //Space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            //Star and Space both
            for(int j=1; j<=i; j++){
                System.out.print(i + " "); 
            }
            System.out.println();
        }
    }
}
