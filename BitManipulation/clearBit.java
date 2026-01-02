public class clearBit {
    public static void main(String[] args) {
        int n = 6;
        int pos = 2;
        int bitMask = 1 << pos;

        int newNum = (~bitMask) & n;  //pos 2 => 0
        System.out.println(newNum);
    }
}
