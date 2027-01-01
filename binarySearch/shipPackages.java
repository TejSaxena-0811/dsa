package binarySearch;



// Capacity to Ship Packages Within D Days
// leetcode 1011







// did this myself: (easier to understand)
// brute force: (tc: O((sum-max)+1) * O(n), sc: O(1))
// public class shipPackages {
//     public static boolean isPossible(int[] arr , int capacity , int days){
//         int count = 1;
//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             if(sum + arr[i] > capacity){
//                 count++;
//                 sum = arr[i];
//             }
//             else{
//                 sum += arr[i];
//             }
//         }
//         if(count <= days){
//             return true;
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,2,3,4,5,6,7,8,9,10};
//         int days = 5;

//         int max = Integer.MIN_VALUE;
//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             sum += arr[i];
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }

//         for(int i = max; i <= sum; i++){
//             if(isPossible(arr , i , days)){
//                 System.out.println(i);
//                 return;
//             }
//         }
//         System.out.println(-1);
//     }
// }













// did this myself: (easier to understand)
// optimized: (tc: O(log((sum-max)+1)) * O(n) , sc: O(1))
public class shipPackages {
    public static boolean isPossible(int[] arr , int capacity , int days){
        int count = 1;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(sum + arr[i] > capacity){
                count++;
                sum = arr[i];
            }
            else{
                sum += arr[i];
            }
        }
        if(count <= days){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;

        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
            if(arr[i] > max){
                max = arr[i];
            }
        }

        int left = max; int right = sum;
        int ans = 0;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(isPossible(arr , mid , days)){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }
}













// striver's solution:
// brute force: (tc: O((sum-max)+1) * O(n), sc: O(1))
// public class shipPackages {
//     public static int findDays(int[] arr , int capacity){
//         int days = 1;
//         int load = 0;
//         for(int i = 0; i < arr.length; i++){
//             if(load + arr[i] > capacity){
//                 days++;
//                 load = arr[i];
//             }
//             else{
//                 load += arr[i];
//             }
//         }
//         return days;
//     }
//     public static int leastWeightCapacity(int[] arr , int days){
//         int max = Integer.MIN_VALUE;
//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             sum += arr[i];
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }

//         for(int i = max; i <= sum; i++){
//             int ans = findDays(arr, i);
//             if(ans <= days){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         // int[] arr = {1,2,3,4,5,6,7,8,9,10};
//         // int days = 5;

//         int[] arr = {3, 2, 2, 4, 1, 4};
//         int days = 3;
//         int x = leastWeightCapacity(arr , days);
//         System.out.println(x);
//     }
// }














// striver's solution:
// optimized: (tc: O(log((sum-max)+1)) * O(n) , sc: O(1))
// public class shipPackages {
//     public static int findDays(int[] arr , int capacity){
//         int days = 1;
//         int load = 0;
//         for(int i = 0; i < arr.length; i++){
//             if(load + arr[i] > capacity){
//                 days++;
//                 load = arr[i];
//             }
//             else{
//                 load += arr[i];
//             }
//         }
//         return days;
//     }
//     public static int leastWeightCapacity(int[] arr , int days){
//         int max = Integer.MIN_VALUE;
//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             sum += arr[i];
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }

//         int left = max; int right = sum;
//         int res = -1;
//         while(left <= right){
//             int mid = left + (right-left)/2;
//             int ans = findDays(arr , mid);
//             if(ans <= days){
//                 res = mid;
//                 right = mid - 1;
//             }
//             else{
//                 left = mid + 1;
//             }
//         }
//         return res;
//     }
//     public static void main(String[] args) {
//         // int[] arr = {1,2,3,4,5,6,7,8,9,10};
//         // int days = 5;

//         int[] arr = {3, 2, 2, 4, 1, 4};
//         int days = 3;
//         int x = leastWeightCapacity(arr , days);
//         System.out.println(x);
//     }
// }
