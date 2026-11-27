public class CircularDoublyLinkedList {

    static class Node {
        int data;
        Node next, prev;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.prev = first;

        second.next = third;
        third.prev = second;

        third.next = first;
        first.prev = third;

        Node temp = first;

        System.out.println("Circular Doubly Linked List:");

        for (int i = 0; i < 3; i++) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
