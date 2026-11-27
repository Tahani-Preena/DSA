import java.util.LinkedList;
import java.util.Queue;

public class LinkedListFIFOQueue {

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<Integer>();

        q.add(15);
        q.add(25);
        q.add(35);

        System.out.println("Queue: " + q);

        System.out.println(q.remove() + " removed");

        System.out.println("Queue after removal: " + q);
    }
}
