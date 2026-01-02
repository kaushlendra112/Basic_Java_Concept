import java.util.Scanner;

public class updateBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1 : Changing position bit to 1\nEnter 0 : Changing position bit to 0\n");
        int operation = sc.nextInt();

        int n = 5;
        int pos = 2;
        int bitMask = 1 << pos;
        int newNum;

        if(operation == 1) newNum = bitMask | n; //setBit
        else newNum = (~bitMask) & n; //clearBit

        System.out.println(newNum);
    }
}
