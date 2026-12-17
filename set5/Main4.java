import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> list = new ArrayList<>();

    public void push(T item) {
        list.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop from an empty stack.");
            return null;
        }
        return list.remove(list.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return list.get(list.size() - 1);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}

public class Main4 {
    public static void main(String[] args) {
        // Integer Stack
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        System.out.println("Top Integer: " + intStack.peek());
        System.out.println("Popped: " + intStack.pop());
        System.out.println("Popped: " + intStack.pop());
        intStack.pop(); // Triggers empty stack message

        System.out.println();

        // String Stack
        Stack<String> strStack = new Stack<>();
        strStack.push("Java");
        strStack.push("Python");
        System.out.println("Top String: " + strStack.peek());
        System.out.println("Popped: " + strStack.pop());
    }
}

