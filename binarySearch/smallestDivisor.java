package binarySearch;


// find the smallest divisor, given a threshold/limit
//leetcode 1283


// the answer will always lie between 1 and the max element of the array.




// brute force: (tc: O(max * n) , sc: O(1))
// public class smallestDivisor {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};
//         int limit = 8;
//         int n = arr.length;

//         int max = Integer.MIN_VALUE;
//         for(int i = 0; i < n; i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }

//         for(int i = 1; i <= max; i++){
//             int sum = 0;
//             for(int j = 0; j < n; j++){
//                 sum += Math.ceil((double)arr[j]/(double)i);
//             }
//             if(sum <= limit){
//                 System.out.println(i);
//                 System.out.println("sum: " + sum);
//                 return;
//             }
//         }
//     }
// }

















// optimized: (tc: O(log(max) * n) , sc: O(1))

public class smallestDivisor {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int limit = 8;
        // int[] arr = {8,4,2,3};
        // int limit = 10;
        int n = arr.length;

        if(n > limit){  // handling edge case.
            System.out.println(-1);
            return;
        }

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        int ans = 0;
        int left = 1; int right = max;
        while(left <= right){
            int mid = left + (right-left)/2;
            int sum = 0;
            for(int i = 0; i < n; i++){
                sum += Math.ceil((double)arr[i]/(double)mid);
            }
            if(sum <= limit){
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












// public class smallestDivisor {
//     public static boolean isPossible(int[] arr , int div , int limit){
//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             sum += Math.ceil((double)arr[i] / (double)div);
//         }
//         if(sum <= limit){
//             return true;
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,2,3,4,5};
//         int limit = 8;

//         int max = Integer.MIN_VALUE;

//         for(int i = 0; i < arr.length; i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }

//         int left = 1; int right = max;
//         int ans = 0;
//         while(left <= right){
//             int mid = left+(right-left)/2;
//             if(isPossible(arr , mid , limit)){
//                 ans = mid;
//                 right = mid - 1;
//             }
//             else{
//                 left = mid + 1;
//             }
//         }
//         System.out.println(ans);
//     }
// }