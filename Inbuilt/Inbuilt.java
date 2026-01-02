// import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Inbuilt {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        // list. => see all function that exist
        list.add(5);
        list.add(2, 4);
        System.out.println(list);

        Stack<Integer> st = new Stack<>();
        // st. => see all fun
        st.pop();
        st.peek();
        st.push(5);
        System.out.println(st);

        //Queue<Integer> q = new ArrayDeque<>();
        Queue<Integer> q = new LinkedList<>();
        //q. => see fun
        q.add(5);
        q.add(7);
        q.remove();
        q.size();
        q.isEmpty();
        System.out.println(q.peek());
        System.out.println(q);
    }
}
