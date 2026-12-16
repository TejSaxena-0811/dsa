package binarySearch;




// brute force: (tc: O((n*m) + ((n*m) * log(n*m))) , sc: O(n))
// import java.util.*;
// public class matrixMedian{
//     public static int findMedian(int[][] arr){
//         int n = arr.length; int m = arr[0].length;
//         int[] arr_1d = new int[n * m];
//         int k = 0;
//         for(int i = 0; i < n; i++){
//             for(int j = 0; j < m; j++){
//                 arr_1d[k] = arr[i][j];
//                 k++;
//             }
//         }

//         Arrays.sort(arr_1d);
//         return arr_1d[arr_1d.length/2];
//     }
//     public static void main(String[] args) {
//         int[][] arr = {{1,4,9} , {2,5,6} , {3,7,8}};
//         System.out.println(findMedian(arr));
//     }
// }













// optimized: (tc: O(log(maxValue) * nlogm) , sc: O(1))
public class matrixMedian{
    public static int countLessThanEqual(int[] row , int mid){  // goal: given a sorted row, count how many values are <= mid.
        int left = 0; int right = row.length-1;
        // finding upper bound:
        // How: Binary search to find the first position where number > mid. That index = count of numbers <= mid.
        int ans = row.length;  // default value
        while(left <= right){
            int m = left + (right-left)/2;
            if(row[m] > mid){
                ans = m;
                right = m - 1;
            }
            else{
                left = m + 1;
            }
        }
        return ans;
    }
    public static int findMedian(int[][] arr){
        int n = arr.length; int m = arr[0].length;
        // note: left and right don't store the index, they store the actual element.
        int left = arr[0][0]; int right = arr[0][m-1];
        for(int i = 0; i < n; i++){ // this is done because only the rows are sorted (row-wise), not column wise.
            left = Math.min(left , arr[i][0]);
            right = Math.max(right , arr[i][m-1]);
        }
        // left = min element in the 2d array | right = max element in the 2d array

        int ans = -1;
        while(left <= right){
            int mid = left + (right-left)/2;  // mid is not an index. It is a guessed number.
            int count = 0;
            for(int i = 0; i < n; i++){
                count += countLessThanEqual(arr[i] , mid); // For each guessed mid, we count how many numbers in the matrix are <= mid.
            }
            if(count < (n * m + 1)/2){ // If the count is less than half of total elements (median index), median must be on RHS. median formula = (n * m + 1)/2.
                left = mid + 1;
            }
            else{ // else, median could be mid ---> store as ans, search left side
                ans = mid;
                right = mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[][] arr = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };
        System.out.println(findMedian(arr));
    }
}


// left = 1
// right = 9
// mid = (1+9)/2 = 5   ← guess median might be 5
// Count numbers ≤ 5 = 5 elements

// We need the 5th smallest (because total 9 → (9+1)/2 = 5)

// So 5 could be the median → search left to verify if smaller exists.




// We are not searching "where is the median located?"
// We are searching "what number is the median?"


// Final one-line intuition
// We guess a number (mid) and check if at least half of the elements are ≤ mid.
// If yes → that number could be our median.
// If no → median is bigger.