// max sum subarray of size k.

public class maxSum_k {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int n = arr.length;
        int k = 3;

        int ms = Integer.MIN_VALUE;

        for(int i = 0; i < n-k; i++){
            int cs = 0;
            for(int j = i; j < i+k; j++){
                cs += arr[j];
            }
            if(cs > ms){
                ms = cs;
            }
        }
        System.out.println("max sum: " + ms);
    }
}
