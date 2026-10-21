package binarySearch;

// first and last occurence of an element in an array. leetcode 34



// brute force:  tc: O(n) , sc: O(1)

// public class firstAndLastOcc {
//     public static void main(String[] args) {
//         int[] arr = {2,4,6,8,8,8,11,13};
//         int x = 8;
//         int n = arr.length;

//         int first = -1; int last = -1;

//         for(int i = 0; i < n; i++){
//             if(arr[i] == x && first == -1){
//                 first = i;
//             }
//             else if(arr[i] == x){
//                 last = i;
//             }
//         }
//         System.out.println(first + " and " + last);
//     }
// }










// optimized (using lb and ub):  tc: O(2 * logn) , sc: O(1)

// public class firstAndLastOcc{
//     public static int lb(int[] arr , int x){
//         int n = arr.length;
//         int ans = n;
//         int left = 0; int right = n-1;
//         while(left <= right){
//             int mid = left + (right - left)/2;
//             if(arr[mid] >= x){
//                 ans = mid;
//                 right = mid - 1;
//             }
//             else{
//                 left = mid + 1;
//             }
//         }
//         return ans;
//     }

//     public static int ub(int[] arr , int x){
//         int n = arr.length;
//         int ans = n;
//         int left = 0; int right = n-1;
//         while(left <= right){
//             int mid = left + (right - left)/2;
//             if(arr[mid] > x){
//                 ans = mid;
//                 right = mid - 1;
//             }
//             else{
//                 left = mid + 1;
//             }
//         }
//         return ans;
//     }
//     public static void main(String[] args) {
//         int[] arr = {2,4,6,8,8,8,11,13};
//         // int[] arr = {2,4,6,11,13};
//         int x = 8;
//         int lb = lb(arr , x);
//         // int ub = ub(arr , x)-1;

//         // In this 1st conditional statement, we are only checking for lb because if lb doesn't exist, then ub will also be invalid, because ub would give an index beyond the last valid position where x could have appeared.
//         if (lb == arr.length || arr[lb] != x) {
//             System.out.println(-1 + " , " + -1);  // Target not found
//         } 
//         else {
//             System.out.println(lb + " , " + (ub(arr, x) - 1));
//         }
//     }
// }












// optimized (using plain binary search, if interviewer does not allow using of lb and ub):

public class firstAndLastOcc{
    public static int firstOcc(int[] arr , int x){
        int n = arr.length;

        int first = -1;

        int left = 0; int right = n-1;

        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] == x){
                first = mid;
                right = mid - 1;
            }
            else if(arr[mid] < x){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return first;
    }
    public static int lastOcc(int[] arr , int x){
        int n = arr.length;
        int last = -1;
        int left = 0; int right = n-1;

        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] == x){
                last = mid;
                left = mid + 1;
            }
            else if(arr[mid] < x){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return last;
    }
    public static void main(String[] args) {
        int[] arr = {2,8,8,8,8,8,11,13};
        int x = 8;
        int first = firstOcc(arr , x);
        int last = lastOcc(arr , x);
        System.out.println(first + " and " + last);

        // to print count of the occurences:
        System.out.println((last - first) + 1);
    }
}