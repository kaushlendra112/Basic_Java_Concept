public class StringBuild {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Kush");

        //charAt()
        System.out.println(sb.charAt(1));

        //setCharAt()
        sb.setCharAt(1, 'a');
        System.out.println(sb);

        //insert
        sb.insert(3, 's');
        System.out.println(sb);

        //delete
        sb.delete(1, 4);
        System.out.println(sb);

        //append
        sb.append("l");
        System.out.println(sb);
    }
}
