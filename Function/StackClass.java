import java.util.*;

public class StackClass{
    public static void pushAtBottom(Stack<Integer> s,int data){
        //base case
        if(s.empty()){
            s.push(data);
            return;
        }

        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1); 
        s.push(2);
        s.push(3);

        //use in reverse the stack
        pushAtBottom(s, 0);

        while(!s.empty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}