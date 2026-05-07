// collection -> List -> ArrayList

import java.util.*;

public class Arraylist {
    public static void main(String[] args)  {
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements in ArrayList using list object
        list.add(100);
        list.add(2);
        list.add(30);

        ArrayList<Integer> arraylist = new ArrayList<>();
        arraylist.add(20);
        arraylist.add(40);
        arraylist.add(50);
        // add multiple element in arrayList
        list.addAll(arraylist);
        System.out.println(list);

        // print ArrayList elements using index
        System.out.println(list.get(2));

        //  print size
        System.out.println("Size of Arraylist: " + list.size());

        // print full ArrayList elements using for loop iterable
        System.out.println("Print whole elements of arraylist : ");
        for (int item : list) {
            System.out.print(item + " , ");
        }
        System.out.println("\n");

        //sort arraylist ascending order
        Collections.sort(list);
        System.out.println("Sorted by element in ascending order of arraylist : "+ list);

        // sort arrayList descending order
        Collections.sort(list, (o1,o2) -> o2 - o1);
        System.out.println("Sorted by element in descending order of arraylist : "+ list);

        //Maximum value in ArrayList
        System.out.println(" Maximum Value in ArrayList : "+Collections.max(list));
        //Minimum value in ArrayList
        System.out.println(" Minimum Value in ArrayList : "+Collections.min(list));
        // print reverse order list
       Collections.reverse(list);
        System.out.println(list);

        // check ArrayList contains elements or not
        System.out.println(list.contains(2)); // result return true otherwise false

        // add element any index but not replaces
        list.add(2,10);
        System.out.println(list);

        // replace the element with existing element
        list.set(2,200);
        System.out.println(list);

        // remove elements from the arraylist
        list.remove(2);
        System.out.println(list);

        // remove element using value
        list.remove(Integer.valueOf(50));

        //clear whole list
        list.clear();
        System.out.println(list);
    }
}
