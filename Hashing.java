import java.util.*;
public class Hashing {
    public static void main(String[] args) {
        //country(key), population(value)
        Hashmap<String, Integer> map = new Hashmap<>();

        //Insertion
        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);

        System.out.println(map);

        //value got updated
        map.put("China", 180);
        System.out.println(map);

        //search
        if(map.containsKey("China")){
            System.out.println("key is present in the map");
        }else{
            System.out.println("key is not present in the map");
        }

        int arr[] = {12, 15, 18};

        for(int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();

        for(Map.Entry<String, Integer> e: map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        Set<String> keys = map.keySet();
        for(String key : keys){
            System.out.println(key + " " + map.get(key));
        }
    }

    
}
