class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class LinkedList {
    Node head;
    void insertAtBeginning(int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }
    void insertAtEnd(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void delete(int data) {

        if (head == null) {
            return;
        }
        if (head.data == data) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null &&
                temp.next.data != data) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }
    void search(int data) {
        Node temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.data == data) {
                System.out.println(
                        "Found at position: " + position);
                return;
            }
            temp = temp.next;
            position++;
        }
        System.out.println("Element not found");
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
public class ImpList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        System.out.println("Original List:");
        list.display();
        list.insertAtBeginning(5);
        System.out.println("After Insertion:");
        list.display();
        list.delete(20);
        System.out.println("After Deletion:");
        list.display();
        list.search(30);
    }
}