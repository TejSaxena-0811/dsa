package binarySearch;


// optimized: (tc: O(log(range) * n)
public class paintersPartition{
    public static boolean isPossible(int[] arr , int maxAllowedSum , int noOfSubarrays){
        int count = 1; // count of subarrays
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(sum + arr[i] <= maxAllowedSum){
                sum += arr[i];
            }
            else{
                count++;
                sum = arr[i];
            }
        }
        if(count > noOfSubarrays){
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {1,10};
        int k = 2;

        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
            if(arr[i] > max){
                max = arr[i];
            }
        }

        int left = max;
        int right = sum;
        int ans = -1;

        while(left <= right){
            int mid = left + (right-left)/2;
            if(isPossible(arr , mid , k)){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        System.out.println(ans);

        

        // int B = 5; // given in the question
        // long result = (long)ans * B;
        // System.out.println(result % mod);
    }
}