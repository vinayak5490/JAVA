import java.util.ArrayList;

public class pairsum_twopointer {
    public static boolean TwoPairSum(ArrayList < Integer > list, int target){
        int lp = 0;s
        int rp = list.size()-1;
        while(lp!=rp){
            //case1
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            //case2
            if(list.get(lp)+list.get(rp)<target){
                lp++;
            }
            else{
                //case3
                rp--;
            }
            
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList < Integer > list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        System.out.println(TwoPairSum(list,8));
    }
}
