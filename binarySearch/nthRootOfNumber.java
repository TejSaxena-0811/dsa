package binarySearch;



// find the nth root of a number.




// brute force:  tc: O(n) , sc: O(1)

// public class nthRootOfNumber{
//     public static void main(String[] args) {
//         int n = 3;
//         int m = 27;
//         for(int i = 1; i <= m; i++){
//             if(Math.pow(i , n) == m){
//                 System.out.println(i);
//                 return;
//             }
//             else if(Math.pow(i , n) > m){
//                 break;
//             }
//         }
//         System.out.println(-1);
//     }
// }











// optimized:  tc: O(logn) , sc: O(1)

// but this will fail in an overflow condition:

// public class nthRootOfNumber {
//     public static void main(String[] args) {
//         int n = 3;
//         int m = 27;
//         int left = 0; int right = m;
//         while(left <= right){
//             int mid = left + (right - left) / 2;
//             if(Math.pow(mid , n) == m){
//                 System.out.println(mid);
//                 return;
//             }
//             else if(Math.pow(mid , n) < m){
//                 left = mid + 1;
//             }
//             else{
//                 right = mid - 1;
//             }
//         }
//         System.out.println(-1);
//     }
// }














// see/do dry run of this to understand properly:

// to avoid overflow condition:

public class nthRootOfNumber{
    public static int func(long mid , int m , int n){
        // Return 1 if mid == m
        // Return 0 if mid < m
        // Return 2 if mid > m

        long ans = 1;
        for(int i = 1; i <= n; i++){
            ans = ans * mid;
            if(ans > m){  // we keep on exponenting it, but if it becomes greater than m, we just break it there, as there is no point in looking further, hence solving the overflow problem.
                return 2;
            }
        }
        if(ans == m){
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) {
        // int n = 10; int m = 1000000000;
        int n = 3;
        int m = 27;

        int left = 1, right = m;  // ans can be m as well if n = 1.
        int res = -1;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            int midN = func(mid, m, n);

            if (midN == 1) {
                res = (int) mid;
                break;
            } else if (midN == 0) {
                left = (int) mid + 1;
            } else {
                right = (int) mid - 1;
            }
        }

        System.out.println(res);
    }
}