// merge overlapping intervals. merge intervals.
// leetcode 56




// brute force:  tc: O(n^2) , sc: O(n)

// import java.util.*;
// public class mergeOverlappingIntervals {
//     public static void main(String[] args) {
//         int[][] arr = { {1, 3}, {8, 10}, {2, 6}, {15, 18} };
//         int n = arr.length;
        
//         Comparator<int[]> com = new Comparator<int[]>(){
//             public int compare(int[] a, int[] b){
//                 return a[0] - b[0];  // sort by the starting value of the interval
//             }
//         };
        
//         // comparator allows for custom sorting. normal sort doesnt work on 2d arrays. sorting still takes O(nlogn) time.
//         Arrays.sort(arr , com);
//         //  {{1,3} , {2,6} , {8,10} , {15,18}}
        
//         List<List<Integer>> merged = new ArrayList<>();
        
//         for(int i = 0; i < n; i++){
//             int start = arr[i][0];
//             int end = arr[i][1];
            
//             // skip if already merged
//             if(!merged.isEmpty() && end <= merged.get(merged.size()-1).get(1)){
//                 continue;
//             }
            
//             // merge overlapping intervals
//             for(int j = i+1; j < n; j++){
//                 if(arr[j][0] <= end){
//                     end = Math.max(end , arr[j][1]);
//                 }
//                 else{
//                     break;  // this break statement exits only the nearest loop.
//                 }
//             }
//             merged.add(Arrays.asList(start , end));
//         }
        
//         for(List<Integer> i: merged){
//             System.out.println(i);
//         }
        
//     }
// }














// optimized:  (tc: O(nlogn) , sc: O(n))

import java.util.*;
public class mergeOverlappingIntervals {
    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {8, 10}, {2, 6}, {15, 18}};
        int n = arr.length;

        // Step 1: Sort intervals based on starting time
        Comparator<int[]> com = new Comparator<int[]>(){
            public int compare(int[] a, int[] b){
                return a[0] - b[0];
            }
        };
        
        Arrays.sort(arr , com);
        //  {{1,3} , {2,6} , {8,10} , {15,18}}

        // Step 2: Create list to hold merged intervals
        List<List<Integer>> merged = new ArrayList<>();

        // Step 3: Merge intervals
        for (int i = 0; i < n; i++) {
            // If merged list is empty OR current interval doesn't overlap
            if (merged.isEmpty() || arr[i][0] > merged.get(merged.size() - 1).get(1)) {
                merged.add(Arrays.asList(arr[i][0], arr[i][1]));
            } else {
                // Overlap exists: merge with the last interval
                int newEnd = Math.max(merged.get(merged.size() - 1).get(1), arr[i][1]);
                merged.get(merged.size() - 1).set(1, newEnd);
            }
        }

        for (List<Integer> interval : merged) {
            System.out.println("[" + interval.get(0) + ", " + interval.get(1) + "]");
        }
    }
}













// leetcode solution:  (using 2d arrays)
// first finding normally using 2d ArrayList, then converting 2d ArrayList to 2d Array in the end.

// import java.util.*;
// class Solution {
//     public int[][] merge(int[][] arr) {
//         int n = arr.length;
//         Comparator<int[]> com = new Comparator<int[]>(){
//             public int compare(int[] a , int[] b){
//                 return (a[0] - b[0]);
//             }
//         };
//         Arrays.sort(arr , com);
//         List<List<Integer>> merged = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             if(merged.isEmpty() || arr[i][0] > merged.get(merged.size()-1).get(1)){
//                 merged.add(Arrays.asList(arr[i][0] , arr[i][1]));
//             }
//             else{
//                 int newEnd = Math.max(merged.get(merged.size()-1).get(1) , arr[i][1]);
//                 merged.get(merged.size()-1).set(1 , newEnd);
//             }
//         }

//         int[][] result = new int[merged.size()][2];
//         for(int i = 0; i < merged.size(); i++){
//             result[i][0] = merged.get(i).get(0);
//             result[i][1] = merged.get(i).get(1);
//         }

//         return result;
//     }
// }