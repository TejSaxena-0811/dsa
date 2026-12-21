package greedy;



// minimum number of platforms required for a railway



// Minimum number of platforms required
// is the same as
// Maximum number of trains present at the station at the same time








// brute force: (tc: O(n^2) , sc: O(1))
// striver's brute force solution is a little incorrect. so this is the correct one:
// public class minNumberOfPlatforms {
//     public static void main(String[] args) {

//         int[] arrival = {900 , 940 , 950 , 1100 , 1500 , 1800};
//         int[] departure = {910 , 1200 , 1120 , 1130 , 1900 , 2000};

//         int n = arrival.length;
//         int maxPlatforms = 0;

//         // Check each train's arrival time
//         for(int i = 0; i < n; i++){
//             int count = 0;

//             // Count how many trains are present at arrival[i]
//             for(int j = 0; j < n; j++){
//                 if(arrival[i] >= arrival[j] && arrival[i] <= departure[j]){
//                     count++;
//                 }
//             }

//             // Update maximum
//             maxPlatforms = Math.max(maxPlatforms, count);
//         }

//         System.out.println(maxPlatforms);
//     }
// }











// optimized: (tc: O(nlogn) , sc: O(1))
import java.util.*;
public class minNumberOfPlatforms{
    public static void main(String[] args) {
        int[] arr = {900 , 940 , 950 , 1100 , 1500 , 1800}; // arrival
        int[] dep = {910 , 1200 , 1120 , 1130 , 1900 , 2000}; // departure

        int n = arr.length;

        Arrays.sort(arr); // 900 , 940 , 950 , 1100 , 1500 , 1800
        Arrays.sort(dep); // 910 , 1120 , 1130 , 1200 , 1900 , 2000

        int i = 0; int j = 0;
        
        int count = 0;
        int max = 0;

        while(i < n){
            if(arr[i] <= dep[j]){
                count++;  // a new train arrives, so increase count. (the similar kind of approach as in moore's voting algo).
                max = Math.max(max , count);
                i++;
            }
            else{
                count--;  // a train departs, so decrement count.
                j++;
            }
        }

        System.out.println(max);
    }
}