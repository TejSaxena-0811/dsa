package binarySearch;



// search in sorted 2d matrix.
// leetcode 74




// brute force: (tc: O(n * m) , sc: O(1))
// public class searchIn2Dmatrix {
//     public static void main(String[] args) {
//         int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//         int target = 8;
        
//         int n = arr.length;
//         int m = arr[0].length;
//         for(int i = 0; i < n; i++){
//             for(int j = 0; j < m; j++){
//                 if(arr[i][j] == target){
//                     System.out.println(true);
//                     return;
//                 }
//             }
//         }
//         System.out.println(false);
//     }
// }













// better: (tc: (O(n) + log(m)) , sc: O(1)) | going to each row and if target lies in that row, do binary search. so binary search is only done once.
// public class searchIn2Dmatrix{
//     public static boolean find(int[][] arr , int target){
//         int n = arr.length;
//         int m = arr[0].length;
//         for(int i = 0; i < n; i++){
//             if(arr[i][0] <= target && target <= arr[i][m-1]){
//                 int left = 0; int right = m-1;
//                 while(left <= right){
//                     int mid = left + (right-left)/2;
//                     if(arr[i][mid] == target){
//                         return true;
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
//         return false;
//     }
//     public static void main(String[] args) {
//         int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
//         int target = 8;
//         boolean ans = find(arr , target);
//         System.out.println(ans);
//     }
// }
















// optimized: (tc: O(log(m*n)) , sc: O(1))
public class searchIn2Dmatrix{
    public static boolean find(int[][] arr , int target){
        int n = arr.length;
        int m = arr[0].length;

        int left = 0; int right = (n*m)-1;

        while(left <= right){
            int mid = left + (right-left)/2;
            int row = mid/m; int col = mid%m; // only by m, not by n.
            if(arr[row][col] == target){
                return true;
            }
            else if(arr[row][col] < target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        int target = 8;
        boolean ans = find(arr , target);
        System.out.println(ans);
    }
}




// {
//     {1,2,3,4},
//     {5,6,7,8},
//     {9,10,11,12}
// }
// this is the given matrix. if we hypothetically flatten it, it will become: [1,2,3,4,5,6,7,8,9,10,11,12];
// we are searching on this hypothetically flattened array in the optimized code.
// hypothetically flattening it because if it is actually flattened, it will take extra time and space.