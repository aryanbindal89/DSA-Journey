package basic.Basic_Package.LinkedList;
import java.util.LinkedList;
import java.util.Scanner;
public class Coding_assignment_2 {
    public static void main(String[] args) {
       java.util.LinkedList<Integer> list = new java.util.LinkedList<>();
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       for(int i = 0; i < n; i++) {
           list.add(sc.nextInt());
       }
    // reversing the input list
    java.util.LinkedList<Integer> reversedList = new java.util.LinkedList<>();
       for(int i = list.size() - 1; i >= 0; i--) {
           reversedList.add(list.get(i));
       }
       System.out.println(reversedList);
    }
}
