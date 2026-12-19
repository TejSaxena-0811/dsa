package binarySearch;

// leetcode 33

// given: search in a sorted rotated array that does not contain duplicates.


// brute: linear search


// optimized:  tc: O(logn) , sc: O(1)
public class sortedRotatedArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int n = arr.length;
        
        int left = 0; int right = n-1;

        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] == target){
                System.out.println(mid);
                return;
            }
            
            if(arr[left] <= arr[mid]){  // this means left part is sorted.
                if(arr[left] <= target && target <= arr[mid]){
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            else{  // this means right part is sorted.
                if(arr[mid] <= target && target <= arr[right]){
                    left = mid + 1;
                }
                else{
                    right = mid - 1;
                }
            }
        }
        System.out.println(-1);
    }
}
