import java.util.ArrayList;
public class arraylistExample{

    public static void swap(ArrayList<Integer> list, int idx1, int idx2){   
        int temp = list.get(idx1);
        // list.get(idx1) = list.get(idx2);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }
    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println(list);
        // int element = list.get(2);
        // System.out.println(element);
        // list.remove(2);
        // System.out.println(list);
        // list.set(2, 3);
        // System.out.println(list);
        // System.out.println(list.contains(1));
        // System.out.println(list.size());
        //print the array list
        // for(int i=0; i<list.size(); i++){
        //     System.out.print(list.get(i) + " ");
        // }
        // for(int i=list.size()-1; i>=0; i--){
        //     System.out.print(list.get(i)+ " ");
        // }
        // int max = Integer.MIN_VALUE;
        // for(int i=0; i<list.size(); i++){
            // if(max < list.get(i)){
            //     max = list.get(i);
            // }
            // max = Math.max(max, list.get(i));
        // }

        // System.out.println("max element = " + max);

        //swap two numbers
        int idx1 = 1 ,idx2 = 3;
        swap(list, idx1, idx2);
        System.out.println(list);
        
    }
}