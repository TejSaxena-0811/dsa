// pascal's triangle (leetcode 118)

// in pascal's triangle, each number is actually a binomial coefficient: C(n,r) = n!/r!(n-r)! , where n = row index, r = col index.


// interviewer can ask this question in 3 ways:
// 1) Given row index and column index, tell the element at that place in pascal's triangle
// 2) Print any nth row of the pascal's triangle.
// 3) Given n, print the entire triangle.


// brute force for 1)
// public class pascalsTriangle {
//     public static void main(String[] args) {
//         int n = 4; // row index (0 based indexing)
//         int r = 2; // col index (0 based indexing)

//         // Calculate the binomial coefficient using the formula: C(n, r) = n! / (r!(n - r)!) ... nCr
//         int nume = 1; // numerator (n!)
//         int d1 = 1;  // denominator 1 (r!)
//         int d2 = 1;  // denominator 2 ((n-r)!)

//         // find n!
//         for(int i = 1; i <= n; i++){
//             nume *= i; 
//         }

//         // find r!
//         for(int i = 1; i <= r; i++){
//             d1 *= i;
//         }

//         // find (n-r)!
//         for(int i = 1; i <= (n - r); i++){
//             d2 *= i;
//         }

//         System.out.println(nume / (d1 * d2));
//     }
// }





// // optimized for 1) ... tc: O(r), sc: O(1)
// public class pascalsTriangle{
//     public static void main(String[] args) {
//         int n = 10;
//         int r = 3;

//         int res = 1;
//         for(int i = 0; i < r; i++){
//             res = res * (n-i);
//             res = res / (i+1);
//         }

//         System.out.println(res);
//     }
// }

// in the above optimized code for 1), instead of all that inside the for loop, we can just write this as well like we have done in the coming parts: res = res * (n-i)/(i+1); 








// brute force for 2) ---> print the complete triangle first, then print the particular row from it.


// int the pascal's triangle, the 1st line has 1 number, 2nd line has 2 numbers, 5th line has 5 numbers, and so on.

// optimized for 2) ... tc: O(n), sc: O(1)
// public class pascalsTriangle {
//     public static void main(String[] args) {
//         int n = 5;
//         // this prints the 5th line according to 0-based indexing.
//         // to print using 1-based indexing:
//         // n = n-1;

//         long res = 1; // First element in the row is always 1
//         System.out.print(res + " ");
        
//         for (int r = 0; r < n; r++) {  // this is the same thing that we did for the optimized solution of 1)
//             res = res * (n - r) / (r+1);
//             System.out.print(res + " ");
//         }
//     }
// }








// optimized for 3) ... tc: O(n^2), sc: O(1)
// public class pascalsTriangle {
//     public static void main(String[] args) {
//         int n = 5;  // Number of rows to print (0-based)

//         for (int row = 0; row <= n; row++) {  // row < n
//             long res = 1;  // First element of each row is always 1
//             System.out.print(res + " ");

//             for (int r = 0; r < row; r++) {
//                 res = res * (row - r) / (r+1);  // this is the same thing that we did for the optimized solution of 1) and 2).
//                 System.out.print(res + " ");
//             }
            
//             System.out.println();  // Move to the next line after each row
//         }
//     }
// }


public class pascalsTriangle {
    public static void main(String[] args) {
        int n = 5;
        
        for(int row = 0; row <= n; row++){  // row < n
            long res = 1;
            System.out.print(res + " ");
            
            for(int i = 0; i < row; i++){
                res = res * (row-i)/(i+1);
                System.out.print(res + " ");
            }
            System.out.println();
        }
    }
}







// leetcode 118 (pascal's triangle):
// import java.util.*;
// class Solution {
//     public static List<List<Integer>> generate(int n) {
//         List<List<Integer>> triangle = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             List<Integer> row = new ArrayList<>();
//             for(int j = 0; j <= i; j++){
//                 if(j == 0 || j == i){
//                     row.add(1); // because, 1st and last elements are awalys 1.
//                 }
//                 else{
//                     // sum of the 2 elements above it:
//                     int val = triangle.get(i-1).get(j-1) + triangle.get(i-1).get(j);  // this is just doing: triangle[i][j] = triangle[i-1][j-1] + triangle[i-1][j]. where triangle[i-1][j-1] is the top left parent of the current element, and triangle[i-1][j] is the top right parent of the current element.
//                     row.add(val);
//                 }
//             }
//             triangle.add(row);
//         }
//         return triangle;
//     }
//     public static void main(String[] args){
//         System.out.println(generate(5));
//     }
// }