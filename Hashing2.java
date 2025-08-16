import java.util.*;
public class Hashing2 {
    public static void main(String[] args) {
        //creating
        Hash_Set<Integer> set  = new Hash_Set<>();

        //insert
        set.add(1); // list.add(el)
        set.add(2); // list.add(el)
        set.add(3); // list.add(el)
        set.add(1); // list.add(el)


        //size
        System.out.println("size of set is: " + set.size());

        //print all elements
        System.out.println(set);

        //search - contains
        // if(set.contains(1)){
        //     System.out.println("set contains the 1");
        // }
        // if(!set.contains(6)){
        //     System.out.println("does not contain");
        // }

        //Delete
        // set.remove(1);
        // if(!set.contains(1)){
        //     System.out.println("does not contain 1 -- we Deleted one");
        // }


        //Iterator

        Iterator it = set.iterator();


        while(it.hasNext()){
            System.out.println(it.next());
        }

         
    }
}
