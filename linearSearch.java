import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of Array : ");
        int size = sc.nextInt();

        int arr[] = new int[size];
        //int arr[] = {2,4,1,6,7};
        System.out.print("Enter Element : ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number, which is need to be search : ");
        int x = sc.nextInt();

        int idx = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == x){
                idx = i;
                break;
            }
        }
        if(idx != -1) System.out.println(x + " is found at index " + idx);
        else System.out.println(x + " is not found in given Array");
    }
}
