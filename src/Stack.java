public class Stack {
    private Node top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    // 1. push(int data): Insert an element at the top
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
        System.out.println(data + " inserted");
    }

    // 2. pop(): Remove and return the top element
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int poppedData = top.data;
        top = top.next;
        size--;
        System.out.println(poppedData + " removed");
        return poppedData;
    }

    // 3. peek(): Return the top element without removing
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    // 4. isEmpty(): Check whether the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // 5. size(): Return total number of elements
    public int size() {
        return size;
    }

    // 6. display(): Display all elements from top to bottom
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node current = top;
        StringBuilder sb = new StringBuilder();
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" → ");
            }
            current = current.next;
        }
        System.out.println(sb.toString());
    }
}