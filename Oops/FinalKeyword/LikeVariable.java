//final is like const in c/c++
//stop re-initilization
public class LikeVariable {
    
    public static void main(String[] args) {
        int marks = 8;
        marks = 9;

        System.out.println(marks);

        final int m = 8;
        m = 5; //error
    }
}
