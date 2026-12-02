package binarySearch;

// single element in sorted array.

// leetcode 540





// brute force 1:  tc: O(n) , sc: O(1)

// public class singleElement {
//     public static void main(String[] args) {
//         int[] arr = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6, 7, 7};
//         int n = arr.length;
        
//         // Handle edge case if array only has 1 element.
//         if (n == 1) {
//             System.out.println(arr[0]);
//             return;
//         }

//         // Check the first element separately
//         if (arr[0] != arr[1]) {
//             System.out.println(arr[0]);
//             return;
//         }
        
//         // Check the last element separately
//         if (arr[n - 1] != arr[n - 2]) {
//             System.out.println(arr[n - 1]);
//             return;
//         }
        
//         // Now handle the middle elements with a simplified loop
//         for (int i = 1; i < n - 1; i++) {
//             if (arr[i] != arr[i - 1] && arr[i] != arr[i + 1]) {
//                 System.out.println(arr[i]);
//                 return;
//             }
//         }

//         System.out.println(-1);  // This should never hit with correct input.
//     }
// }












// brute force 2:  tc: O(n) , sc: O(1)

// public class singleElement{
//     public static void main(String[] args) {
//         int[] arr = {1,1,2,2,3,3,4,5,5,6,6,7,7};
//         int n = arr.length;
//         int res = 0;

//         for(int i = 0; i < n; i++){
//             res ^= arr[i];
//         }
//         System.out.println(res);
//     }
// }












// optimized:  tc: O(logn) , sc: O(1)
// did this myself :)

// public class singleElement {
//     public static void main(String[] args) {
//         int[] arr = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
//         int n = arr.length;
        
//         // edge cases:
//         if(n == 1){
//             System.out.println(arr[0]);
//             return;
//         }
//         if(arr[0] != arr[1]){
//             System.out.println(arr[0]);
//             return;
//         }
//         if(arr[n-1] != arr[n-2]){
//             System.out.println(arr[n-1]);
//             return;
//         }
        
//         int left = 1; int right = n-2;  // as we have taken care of the first and last element in the edge cases.
//         while(left <= right){
//             int mid = left + (right-left)/2;
//             if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]){
//                 System.out.println(arr[mid]);
//                 return;
//             }
//             if(mid % 2 != 0){
//                 if(arr[mid-1] == arr[mid]){
//                     left = mid + 1;
//                 }
//                 else{
//                     right = mid - 1;
//                 }
//             }
//             else{
//                 if(arr[mid+1] == arr[mid]){
//                     left = mid + 1;
//                 }
//                 else{
//                     right = mid - 1;
//                 }
//             }
//         }
//         System.out.println(-1);
//     }
// }













// optimized (cleaner):  tc: O(logn) , sc: O(1)

public class singleElement {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        int n = arr.length;
        
        // edge cases:
        if(n == 1){
            System.out.println(arr[0]);
            return;
        }
        if(arr[0] != arr[1]){
            System.out.println(arr[0]);
            return;
        }
        if(arr[n-1] != arr[n-2]){
            System.out.println(arr[n-1]);
            return;
        }
        
        int left = 1; int right = n-2;  // as we have taken care of the first and last element in the edge cases.
        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]){
                System.out.println(arr[mid]);
                return;
            }
            if((mid % 2 != 0 && arr[mid-1] == arr[mid]) || (mid % 2 == 0 && arr[mid+1] == arr[mid])){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        System.out.println(-1);
    }
}