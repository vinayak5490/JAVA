import java.util.*;;

public class PrefixProblem {
    static class Node{
        Node[] children = new Node[26];
        boolean eow = false;
        int freq;

        Node(){
            for(int i=0; i<children.length; i++){
                children[i] = null;
            }
            freq = 1;
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                //create a new node
                curr.children[idx] = new Node();
            }
            else{
                curr.children[idx].freq++;
            }

            curr = curr.children[idx];
        }
    }

    public static String findUniquePrefix(String word){
        Node curr = root;
        StringBuilder prefix = new StringBuilder();

        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            prefix.append(word.charAt(i));
            curr = curr.children[idx];
            if(curr.freq == 1){
                //found a uniqe prefix
                return prefix.toString();
            }
        }
        return prefix.toString();
    }
    public static void main(String[] args) {
        String arr[] = {"zebra", "dog", "duck", "dove"};
        for(int i=0; i<arr.length; i++){
            insert(arr[i]);
        }

        List<String> uniquePrefix = new ArrayList<>();
        for(String word : arr){
            uniquePrefix.add(findUniquePrefix(word));
        }

        String[] result = uniquePrefix.toArray(new String[0]);

        System.out.println(Arrays.toString(result));;
    }
}
