// sliding window

// chocolate distribution problem. GFG

import java.util.Arrays;

public class chocolateDistribution {
    public static void main(String[] args) {
        int[] arr = {7, 3, 2, 4, 9, 12, 56};
        Arrays.sort(arr);
        int n = arr.length;
        int m = 3;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int res = Integer.MAX_VALUE;  // result
        
        for(int i = 0; i < n-m+1; i++){  // or ---> i <= n-m
            min = arr[i];
            max = arr[i+m-1];
            res = Math.min(res , max-min);
        }
        System.out.println(res);
    }
}
