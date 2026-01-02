public class keypad {
    public static String keypad[] = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

    public static void comb(String str,int idx,String combination){
        if(idx == str.length()){
            System.out.print(combination + " ");
            return;
        }

        char currChar = str.charAt(idx);
        String s = keypad[currChar - '0'];
        for(int i=0; i<s.length(); i++){
            comb(str, idx+1, combination+s.charAt(i));
        }
    }

    public static void main(String[] args) {
        String str = "23";
        comb(str, 0, "");
    }
}
