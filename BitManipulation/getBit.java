public class getBit {
    public static void main(String[] args) {
        int n = 5;
        int pos = 2; //pos = idx from right to left
        int bitMask = n << pos;

        if((bitMask & n) == 0) System.out.println("Bit at pos " + pos + " was 0");
        else System.out.println("Bit at pos " + pos + " was 1");
    }
}
