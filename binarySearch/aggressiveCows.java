package binarySearch;





// brute force:
// import java.util.*;
// public class aggressiveCows {
//     public static boolean isPossible(int[] arr , int minDistBetweenCows , int cows){
//         int countCows = 1; int lastStallPos = arr[0];
//         for(int i = 1; i < arr.length; i++){
//             if(arr[i] - lastStallPos >= minDistBetweenCows){
//                 countCows++;
//                 lastStallPos = arr[i];
//             }
//             if(countCows == cows){
//                 return true;
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] arr = {1,2,4,9,8};
//         int cows = 3;
//         int n = arr.length;

//         Arrays.sort(arr);

//         // minimum possible distance will be 1
//         int maxDist = arr[n - 1] - arr[0];  // maximum possible distance

//         int ans = -1;
//         for(int i = 1; i <= maxDist; i++){
//             if(isPossible(arr, i, cows) == true){
//                 ans = i;
//             }
//         }
//         System.out.println(ans);
//     }
// }












// optimized: (tc: O(log(range) * O(n)) , sc: O(1))
import java.util.*;
public class aggressiveCows {
    public static boolean isPossible(int[] arr , int minDistBetweenCows , int cows){
        int countCows = 1; int lastStallPos = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] - lastStallPos >= minDistBetweenCows){
                countCows++;
                lastStallPos = arr[i];
            }
            if(countCows == cows){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,4,9,8};
        int cows = 3;
        int n = arr.length;

        Arrays.sort(arr);
        
        int maxDist = arr[n - 1] - arr[0];  // maximum possible distance

        int left = 1; int right = maxDist;  // minimum possible distance = left = 1 | maximum possible distance = right = arr[n-1] - arr[0]
        int ans = -1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(isPossible(arr , mid , cows) == true){
                ans = mid;
                left = mid + 1;  // we go on searching the RHS because we want to find the maximum possible value. so if mid is a possible value, then the chance of an even greater possible value than that would be on the right only.
            }
            else{
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }
}
