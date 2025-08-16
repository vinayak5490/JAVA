public class Solution {
    public int removeDuplicates(int nums[]) {
       int i=0;
       int j=1;
       int k =0;
       while(j<nums.length){
           if(nums[i] == nums[j]){
               i++;
               j++;
           }
           else{
               k++;
           }
       }
       return k;
    }

    public static void main(String[] args){
        int nums[] = {1, 1, 2};
        System.out.println(removeDuplicates(nums));
    }
}