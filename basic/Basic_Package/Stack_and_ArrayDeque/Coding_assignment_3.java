package basic.Basic_Package.Stack_and_ArrayDeque;

import java.util.Stack;
import java.util.Scanner;

public class Coding_assignment_3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine();

        Stack<Character> stack = new Stack<>();

        int b = a.length();

        // Push characters in normal order
        for (int i = 0; i < b; i++) {
            stack.push(a.charAt(i));
        }

        // Pop characters in reverse order
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }

        sc.close();
    }
}

//Time Complexity: o(n)
//Space Complexity: o(n)