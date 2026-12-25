package basic.Basic_Package.Stack_and_ArrayDeque;
import java.util.Deque;
public class ArrayDeque_as_a_Stack {
    public static void main(String[] args) {
        Deque<Integer> stack = new java.util.ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack); 
        System.out.println(stack.pop());
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack);
        System.out.println(stack.isEmpty());
    }
}
