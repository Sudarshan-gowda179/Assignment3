package Module10;

public class Node {
    int data;
    Node next;

    // Constructor
    Node(int d) {
        data = d;
        next = null;
    }
}

 class SinglyLinkedList {
    Node head;  // head of list

    // Insert a new node at the end
    public void insert(int data) {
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

    // Display the linked list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // Insert elements
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        // Display elements
        System.out.println("Elements of the linked list:");
        list.display();
    }
}
