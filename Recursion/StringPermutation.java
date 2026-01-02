public class StringPermutation {
    private static void printP(String str, String s) {
        if(str.equals("")){ //Don't use (str == "") in java
            System.out.println(s);
            return;
        }
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            String left = str.substring(0, i); //left to ch
            String right = str.substring(i+1); //right to ch
            String rem = left + right;
            printP(rem, s+ch);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        printP(str, ""); //Time comp = O(n!)
    }
}
