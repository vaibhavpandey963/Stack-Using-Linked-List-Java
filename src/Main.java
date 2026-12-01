public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(30);
        stack.push(20);

        stack.display();
        
        System.out.println("peek() -> " + stack.peek());
        
        stack.pop();
        stack.display();
        
        System.out.println("size() -> " + stack.size());
        System.out.println("isEmpty() -> " + stack.isEmpty());
        
        stack.pop();
        stack.pop();
        
        System.out.println("isEmpty() -> " + stack.isEmpty());
        
        stack.pop(); // Stack Underflow check
    }
}