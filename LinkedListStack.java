import java.util.LinkedList;

public class LinkedListStack {

    public static void main(String[] args) {

        LinkedList<Integer> stk = new LinkedList<Integer>();

        stk.push(130);
        stk.push(270);
        stk.push(390);

        System.out.println("Stack: " + stk);

        System.out.println(stk.pop() + " popped");

        System.out.println("Stack after pop: " + stk);
    }
}
