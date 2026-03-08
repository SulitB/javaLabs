package lr9;

public class Example5Tail {
    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(0, null);
        Node tail = head;

        for (int i = 1; i < 10; i++) {
            tail.next = new Node(i, null);
            tail = tail.next;
        }

        print(head);
    }

    static void print(Node head) {
        Node ref = head;
        while (ref != null) {
            System.out.print(ref.value + " ");
            ref = ref.next;
        }
    }
}
