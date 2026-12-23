package basic.Basic_Package.Array_list;
import java.util.ArrayList;  // --> Convert an array to ArrayList in Java
import java.util.Scanner; // --> Import the Scanner class to read input from the user

public class ArrayList_in_Java {
   

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         ArrayList<Integer> arrayList = new ArrayList<Integer>();
         
       /*   Understand each part:
            Part	Meaning
            ArrayList	Class name
            <Integer>	Type of elements
            arrayList	Variable name
            new	Creates an object
            ArrayList<>()	Constructor
We cannot directly use primitive data types inside generics.
            Primitive	Wrapper class
            int	Integer
            float	Float
            double	Double
            char	Character
            boolean	Boolean
        arrayList.add(10);// --> Add an element to the ArrayList


        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.add(50);
        arrayList.add(1, 50); // --> Add an element at a specific index
        arrayList.set(1, 100);// --> Update an element at a specific index
        arrayList.remove(1);// --> Remove an element at a specific index
        arrayList.remove(Integer.valueOf(20));// --> Remove an element by value
        System.out.println(arrayList);
        System.out.println(arrayList.get(0));// --> Get an element at a specific index
        System.out.println(arrayList.size());// --> Get the size of the ArrayList
        System.out.println(arrayList.contains(10));// --> Check if an element exists in the ArrayList
        System.out.println(arrayList.contains(90));// --> Check if an element exists in the ArrayList
*/

/* 
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.add(50);
        arrayList.add(60);
        arrayList.add(70);
        arrayList.add(80);
        arrayList.add(90);
        arrayList.add(100);

        */
        /* 
        Normal for loop
        for(int i = 0; i < arrayList.size(); i++) {
    System.out.println(arrayList.get(i));
}
    */

/* Enhanced for loop */
/* 
   for(int num : arrayList) {
    System.out.println(num);
}
    */


 int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            arrayList.add(sc.nextInt());
        }

        System.out.println(arrayList);
sc.close();
    }
}
