public class duplicate {
    public static boolean[] map = new boolean[26];

    public static void removeDuplicates(String str,int idx,String newString){
        if(idx == str.length()){
            System.out.println(newString);
            return;
        }

        char current = str.charAt(idx);
        if(map[current - 'a']){
            removeDuplicates(str, idx+1, newString);
        }
        else{
            newString += current;
            map[current - 'a'] = true;
            removeDuplicates(str, idx+1, newString);
        }
    }
    public static void main(String[] args) {
        //we consider given string have only small letter
        String str = "abbccda";
        removeDuplicates(str, 0, "");
    }
}
