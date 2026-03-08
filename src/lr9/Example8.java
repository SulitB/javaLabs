package lr9;

import java.util.Scanner;

public class Example8 {
    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    static class MyLinkedList {
        Node head;

        // --------------------------
        // а) Методы с использованием цикла
        // --------------------------

        public void createHead(int n, Scanner scanner) {
            head = null;
            for (int i = 0; i < n; i++) {
                System.out.print("Введите значение: ");
                int value = scanner.nextInt();
                head = new Node(value, head);
            }
        }

        public void createTail(int n, Scanner scanner) {
            head = null;
            Node tail = null;

            for (int i = 0; i < n; i++) {
                System.out.print("Введите значение: ");
                int value = scanner.nextInt();
                Node newNode = new Node(value, null);

                if (head == null) {
                    head = newNode;
                    tail = newNode;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                }
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Node ref = head;
            while (ref != null) {
                sb.append(ref.value).append(" ");
                ref = ref.next;
            }
            return sb.toString().trim();
        }

        public void addFirst(int value) {
            head = new Node(value, head);
        }

        public void addLast(int value) {
            Node newNode = new Node(value, null);
            if (head == null) {
                head = newNode;
                return;
            }

            Node ref = head;
            while (ref.next != null) {
                ref = ref.next;
            }
            ref.next = newNode;
        }

        public void insert(int index, int value) {
            if (index <= 0 || head == null) {
                addFirst(value);
                return;
            }

            Node ref = head;
            int k = 0;
            while (ref.next != null && k < index - 1) {
                ref = ref.next;
                k++;
            }

            Node newNode = new Node(value, ref.next);
            ref.next = newNode;
        }

        public void removeFirst() {
            if (head != null) {
                head = head.next;
            }
        }

        public void removeLast() {
            if (head == null) return;
            if (head.next == null) {
                head = null;
                return;
            }

            Node ref = head;
            while (ref.next.next != null) {
                ref = ref.next;
            }
            ref.next = null;
        }

        public void remove(int index) {
            if (head == null) return;
            if (index <= 0) {
                removeFirst();
                return;
            }

            Node ref = head;
            int k = 0;
            while (ref.next != null && ref.next.next != null && k < index - 1) {
                ref = ref.next;
                k++;
            }

            if (ref.next != null) {
                ref.next = ref.next.next;
            }
        }

        // --------------------------
        // б) Методы с использованием рекурсии
        // --------------------------

        public void createHeadRec(int n, Scanner scanner) {
            head = null;
            createHeadRecInternal(n, scanner);
        }

        private void createHeadRecInternal(int n, Scanner scanner) {
            if (n == 0) return;
            System.out.print("Введите значение: ");
            int value = scanner.nextInt();
            head = new Node(value, head);
            createHeadRecInternal(n - 1, scanner);
        }

        public void createTailRec(int n, Scanner scanner) {
            head = createTailRecInternal(n, scanner);
        }

        private Node createTailRecInternal(int n, Scanner scanner) {
            if (n == 0) return null;
            System.out.print("Введите значение: ");
            int value = scanner.nextInt();
            return new Node(value, createTailRecInternal(n - 1, scanner));
        }

        public String toStringRec() {
            return toStringRecInternal(head).trim();
        }

        private String toStringRecInternal(Node node) {
            if (node == null) return "";
            return node.value + " " + toStringRecInternal(node.next);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyLinkedList list = new MyLinkedList();

        System.out.print("Введите количество элементов: ");
        int n = scanner.nextInt();

        System.out.println("\nСоздание списка с хвоста:");
        list.createTail(n, scanner);
        System.out.println("Список: " + list);

        list.addFirst(100);
        System.out.println("После addFirst(100): " + list);

        list.addLast(200);
        System.out.println("После addLast(200): " + list);

        list.insert(2, 500);
        System.out.println("После insert(2, 500): " + list);

        list.removeFirst();
        System.out.println("После removeFirst(): " + list);

        list.removeLast();
        System.out.println("После removeLast(): " + list);

        list.remove(2);
        System.out.println("После remove(2): " + list);

        System.out.println("\nРекурсивный вывод:");
        System.out.println(list.toStringRec());
    }
}
