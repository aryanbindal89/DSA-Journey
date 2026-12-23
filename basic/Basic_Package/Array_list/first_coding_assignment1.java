package basic.Basic_Package.Array_list;
import java.util.Scanner;
import java.util.ArrayList;


public class first_coding_assignment1 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> list = new ArrayList<Integer>();
    int n = sc.nextInt();
    for(int i = 0; i < n; i++) {
        list.add(sc.nextInt());
    }
   int max = list.get(0);
    for(int i = 1; i < list.size(); i++) {
          if(list.get(i) > max) {
                max = list.get(i);
          }
     }
     System.out.println(max);
     sc.close();
     }
}
