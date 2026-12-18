// was asked in samsung, amazon, microsoft.

// have to calculate the sum of both diagonals here, and have to make sure that the overlapping element is not counted twice, that is, usually the middle element comes in both diagonals, here it should only be added once.


//brute force  [O(n^2)]
// public class diagonalSum {
//     public static void main(String[] args) {
//         int[][] arr = {
//             {1,2,3,4},
//             {5,6,7,8},
//             {9,10,11,12},
//             {13,14,15,16}
//         };
//         int n = arr.length;
        
//         int sum = 0;
        
//         for(int i = 0; i < arr.length; i++){
//             for(int j = 0; j < arr[0].length; j++){
//                 if(i == j){
//                     sum+=arr[i][j];
//                 }
//                 else if (i+j == n-1){
//                     sum+=arr[i][j];
//                 }
//             }
//         }
//         System.out.println(sum);
//     }
// }



//optimized:  [O(n)]
public class diagonalSum{
    public static void main(String[] args){
        int[][] arr = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        
        int n = arr.length;
        int sum = 0;

        for(int i = 0; i < arr.length; i++){
            //primary diagonal
            sum+=arr[i][i];
            
            //secondary diagonal
            if(i != n-i-1){
                sum+=arr[i][n-i-1];  // original condition: i+j == n-1 ---> j == n-1-i
            }
        }
        System.out.println(sum);
    }
}