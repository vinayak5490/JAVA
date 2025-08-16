import java.util.*;
public class stock {
    public static void main(String[] args) {
        //brute force o(N2)
        int[] prices = {100, 101, 102, 98, 96, 99, 103, 100};
        int n = prices.length;
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(prices[j] > prices[i]){
                    arr[i] = j-i;
                    break;
                }
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }

        //optimized O(n)
        int[] a = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i=n-1; i>=0; i++){
            while(!st.isEmpty() && prices[st.peek()] <= prices[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                a[i] = st.peek() - i;
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(a[i]);
        }
        // expected output = [1, 1, 1, 4, 2, 1, 1, 0, 0]
    }
}
