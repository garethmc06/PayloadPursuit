package test;
import adt.ArrayStack;

public class ArrayStackTest {
    public static void main(String[] args){
        // Testing the ArrayStack Implementation
        ArrayStack<String> testStack = new ArrayStack<>(3);
        System.out.println("Is stack empty? " + testStack.isEmpty()); // true
        testStack.push("A");
        testStack.push("B");
        testStack.push("C");
        System.out.println("Is stack empty? " + testStack.isEmpty()); // false
        System.out.println("Top of stack: " + testStack.peek()); // C
        System.out.println("Stack size: " + testStack.size()); // 3
        System.out.println("Pop Three times and check if empty");
        for(int i = 0; i < 3; i++) {
            System.out.println("Popped: " + testStack.pop());
        }
        System.out.println("Is stack empty? " + testStack.isEmpty()); // true
        System.out.println("Pop from empty stack (should throw exception):");
        try{
            testStack.pop();
            System.out.println("Pop from empty stack did not throw exception (unexpected)");
        } catch(IllegalStateException e){
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        System.out.println("Push 4 items into capacity 3 stack (should throw exception):\n");
        try{
            testStack.push("A");
            testStack.push("B");
            testStack.push("C");
            testStack.push("D"); // This should throw an exception
            System.out.println("Push into full stack did not throw exception (unexpected)");
        } catch(IllegalStateException e){
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        System.out.println("Clearing stack and checking size:");
        testStack.clear();
        System.out.println("Stack size after clear: " + testStack.size()); // 0

    }
}
