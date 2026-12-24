package basic.Basic_Package.LinkedList;
import java.util.LinkedList;
import java.util.Scanner;
public class LinkedList_in_Java {
    public static void main(String[] args) {
        // Create a LinkedList
           Scanner sc = new Scanner(System.in);

        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> reversed = new LinkedList<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Reversal logic
        for (int num : list) {
            reversed.addFirst(num);
        }

        System.out.println(reversed);

        sc.close();
    }
}
