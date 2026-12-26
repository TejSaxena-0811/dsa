package binarySearch;

// Koko eating bananas
// leetcode 875



// we have to return a min integer such that koko can eat all bananas within h hours. how many banans should koko eat per hour so that time <= h.







// tc: O(n * max) , sc: O(1)

// public class KokoEatingBananas {
//     public static int findMax(int[] arr){  // function for finding max element in the array
//         int n = arr.length;
//         int max = Integer.MIN_VALUE;
//         for(int i = 0; i < n; i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }
//         return max;
//     }
//     public static int calculateTotalHours(int[] arr , int hourly){
//         int n = arr.length;
//         int totalHours = 0;
//         for(int i = 0; i < n; i++){
//             totalHours += Math.ceil((double)arr[i] / (double)hourly);  // why using (double) is important: In Java, when you divide two integers, the result is truncated to an integer (i.e., it discards the decimal part).
//         }
//         return totalHours;
//     }
//     public static int minimumRateToEatBananas(int[] arr , int h){
//         int max = findMax(arr);
//         // finding the minimum number of hours required:
//         for(int i = 1; i <= max; i++){  // i = number of bananas per hour.
//             int reqTime = calculateTotalHours(arr , i);
//             if(reqTime <= h){
//                 return i;
//             }
//         }

//         return max;  // dummy return statement
//     }
//     public static void main(String[] args) {
//         int[] arr = {3,6,7,11};
//         int h = 8;
//         int ans = minimumRateToEatBananas(arr , h);
//         System.out.println(ans);
//     }
// }














// optimized:  tc: O(n * log(max)) , sc: O(1)
// we are now just using binary search in the minimumRateToEatBananas function, instead of the O(n) for loop. Rest all is same as brute.

public class KokoEatingBananas{
    public static int findMax(int[] arr){  // function for finding max element in the array
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    public static int calculateTotalHours(int[] arr , int hourly){
        int n = arr.length;
        int totalHours = 0;
        for(int i = 0; i < n; i++){
            totalHours += Math.ceil((double)arr[i] / (double)hourly);  // why using (double) is important: In Java, when you divide two integers, the result is truncated to an integer (i.e., it discards the decimal part).
        }
        return totalHours;
    }
    public static int minimumRateToEatBananas(int[] arr , int h){
        // using binary search, finding the minimum number of hours required:
        int left = 1; int right = findMax(arr);
        int ans = 0;
        while(left <= right){
            int mid = left + (right-left)/2;
            int totalHours = calculateTotalHours(arr , mid);
            if(totalHours <= h){
                ans = mid;
                right = mid - 1;  // looking for an even minimum value on the left side.
            }
            else{
                left = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {3,6,7,11};
        int h = 8;
        int ans = minimumRateToEatBananas(arr , h);
        System.out.println(ans);
    }
}