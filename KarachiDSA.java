import java.util.Scanner;

// ======================================================
// Complaint Class
// ======================================================
class Complaint {
    int id;
    String name;
    String area;
    int priority;

    Complaint(int id, String name, String area, int priority) {
        this.id = id;
        this.name = name;
        this.area = area;
        this.priority = priority;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Area: " + area + ", Priority: " + priority;
    }
}

// ======================================================
// SINGLE LINKED LIST
// ======================================================
class SingleLinkedList {
    class Node {
        Complaint data;
        Node next;

        Node(Complaint c) {
            data = c;
        }
    }

    Node head;

    void add(Complaint c) {
        Node newNode = new Node(c);
        if (head == null) {
            head = newNode;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = newNode;
    }

    Complaint search(int id) {
        Node t = head;
        while (t != null) {
            if (t.data.id == id) return t.data;
            t = t.next;
        }
        return null;
    }

    void display() {
        Node t = head;
        while (t != null) {
            System.out.println(t.data);
            t = t.next;
        }
    }
}

// ======================================================
// DOUBLE LINKED LIST
// ======================================================
class DoubleLinkedList {
    class Node {
        Complaint data;
        Node next, prev;

        Node(Complaint c) {
            data = c;
        }
    }

    Node head;

    void add(Complaint c) {
        Node newNode = new Node(c);
        if (head == null) {
            head = newNode;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = newNode;
        newNode.prev = t;
    }

    void displayForward() {
        Node t = head;
        while (t != null) {
            System.out.println(t.data);
            t = t.next;
        }
    }
}

// ======================================================
// QUEUE
// ======================================================
class Queue {
    Complaint[] arr = new Complaint[50];
    int front = 0, rear = 0;

    void enqueue(Complaint c) {
        arr[rear++] = c;
    }

    Complaint dequeue() {
        if (front == rear) return null;
        return arr[front++];
    }
}

// ======================================================
// STACK (Undo Feature)
// ======================================================
class Stack {
    Complaint[] arr = new Complaint[50];
    int top = -1;

    void push(Complaint c) {
        arr[++top] = c;
    }

    Complaint pop() {
        if (top == -1) return null;
        return arr[top--];
    }
}

// ======================================================
// HASH TABLE (Duplicate Check)
// ======================================================
class HashTable {
    boolean[] table = new boolean[1000];

    boolean exists(int id) {
        return table[id];
    }

    void insert(int id) {
        table[id] = true;
    }
}

// ======================================================
// SORTING (Simple Bubble Sort)
// ======================================================
class Sorting {
    void bubbleSort(Complaint[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].id > arr[j + 1].id) {
                    Complaint temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}

// ======================================================
// MAIN APPLICATION
// ======================================================
public class KarachiDSA {

    // Static variable to keep track of the last used ID
    static int currentId = 1;

    public static void main(String[] args) {

        SingleLinkedList sList = new SingleLinkedList();
        DoubleLinkedList dList = new DoubleLinkedList();
        Queue queue = new Queue();
        Stack undo = new Stack();
        HashTable hash = new HashTable();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- City1 Complaint System ---");
            System.out.println("1. Add Complaint");
            System.out.println("2. Search Complaint");
            System.out.println("3. Process Complaint (Queue)");
            System.out.println("4. Undo Last Add");
            System.out.println("5. Show All (Single Linked List)");
            System.out.println("6. Show All (Double Linked List)");
            System.out.println("7. Sort Complaints by ID");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();

            if (ch == 0) break;

            switch (ch) {

                case 1:
                    // Automatically assign a unique complaint ID
                    int id = currentId++;
                    System.out.println("Assigned Complaint ID: " + id);

                    if (hash.exists(id)) {
                        System.out.println("Duplicate complaint not allowed!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Area: ");
                    String area = sc.next();

                    System.out.print("Enter Priority: ");
                    int pr = sc.nextInt();

                    Complaint c = new Complaint(id, name, area, pr);

                    sList.add(c);
                    dList.add(c);
                    queue.enqueue(c);
                    undo.push(c);
                    hash.insert(id);

                    System.out.println("Complaint Added!");
                    break;

                case 2:
                    System.out.print("Enter Complaint ID: ");
                    int sid = sc.nextInt();
                    Complaint found = sList.search(sid);
                    if (found != null) System.out.println(found);
                    else System.out.println("Not Found!");
                    break;

                case 3:
                    Complaint processed = queue.dequeue();
                    if (processed != null)
                        System.out.println("Processed: " + processed);
                    else
                        System.out.println("Queue Empty!");
                    break;

                case 4:
                    Complaint undone = undo.pop();
                    if (undone != null)
                        System.out.println("Undo Removed: " + undone);
                    else
                        System.out.println("Nothing to undo!");
                    break;

                case 5:
                    System.out.println("\nSingle Linked List:");
                    sList.display();
                    break;

                case 6:
                    System.out.println("\nDouble Linked List:");
                    dList.displayForward();
                    break;

                case 7:
                    System.out.println("Sorting by ID...");

                    Complaint[] arr = new Complaint[50];
                    int count = 0;

                    SingleLinkedList.Node t = sList.head;
                    while (t != null) {
                        arr[count++] = t.data;
                        t = t.next;
                    }

                    new Sorting().bubbleSort(arr, count);

                    for (int i = 0; i < count; i++)
                        System.out.println(arr[i]);

                    break;
            }
        }
    }
}
