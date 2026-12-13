package binarySearch;


// search in 2d matrix - II
// leetcode 240






// brute force: (tc: O(n * m) , sc: O(1))
// linearly search every element of the matrix.






// better: (tc: O(n) + logm , sc: O(1)) ... hmm
// as every row is sorted in the matrix, apply binary search on every row.
// import java.util.*;
// public class searchIn2Dmatrix_2 {
//     public static void main(String[] args) {
//         int[][] arr = {
//             {10,20,30,40},
//             {15,25,35,45},
//             {27,29,37,48},
//             {32,33,39,50}
//         };
        
//         int target = 33;
        
//         int n = arr.length;
//         int m = arr[0].length;
        
//         for(int i = 0; i < n; i++){
//             if(arr[i][0] <= target && target <= arr[i][m-1]){
//                 int left = 0; int right = m-1;
//                 while(left <= right){
//                     int mid = left + (right-left)/2;
//                     if(arr[i][mid] == target){
//                         System.out.println(i + " and " + mid);
//                         // return new int[]{i , mid};
//                         return;
//                     }
//                     else if(arr[i][mid] < target){
//                         left = mid + 1;
//                     }
//                     else{
//                         right = mid - 1;
//                     }
//                 }
//             }
//         }
//         System.out.println(-1 + " and " + -1);
//         // return new int[]{-1 , -1};
//     }
// }











// Staircase Search

// -the matrix (or 2D array) has each individual row sorted, and each individual column sorted.
// -this could have been solved using linear search and binary search , but would have taken larger time complexity.
// -using "Staircase Search" to search it:
// -staircase search: either starting from the top-right corner element, or the bottom-left corner element, and going up,down , left, right from there depending on the condition.


// optimized: time complexity: O(n+m) [staircase search]

public class searchIn2Dmatrix_2 {
    public static void main(String[] args) {
        int[][] arr = {
            {10,20,30,40},
            {15,25,35,45},
            {27,29,37,48},
            {32,33,39,50}
        };
        
        int target = 33;
        
        // starting from the top-right corner element.
        int row = 0;
        int col = arr[0].length-1;
        
        while(row < arr.length && col >= 0){
            if(arr[row][col] == target){
                System.out.println("Found at: " + row+","+col);
                return;
            }
            
            else if (target < arr[row][col]){
                col--;  // go left
            }
            
            else if (target > arr[row][col]){
                row++;  // go down
            }
        }
        System.out.println("Key not found!");
    }
}