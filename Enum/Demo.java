/*
 * enum is like a class,
 * but we can't extends it like class
 */
enum Status{
    Running, Failed, Pending, Success; //these are constant
}

public class Demo {
    public static void main(String[] args) {
        Status st = Status.Pending;
        System.out.println(st);
        System.out.println(st.ordinal());

        Status[] ss = Status.values();
        for(Status s : ss){
            System.out.println(s + " " + s.ordinal());
        }

        // enum in java extends Enum class
        System.out.println(st.getClass().getSuperclass());
        
    }
}
