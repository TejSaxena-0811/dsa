package binarySearch;





// optimized: (tc: O(log(range) * n)
// use this one:
public class bookAllocationProblem{
    // this function is only a check to see if we can allocate without exceeding max pages.
    public static boolean isPossible(int[] arr , int maxAllowedPages , int noOfStudents){
        int count = 1; int pages = 0;
        for(int i = 0; i < arr.length; i++){
            if(pages + arr[i] <= maxAllowedPages){
                pages += arr[i];
            }
            else{
                count++;
                pages = arr[i];
            }
        }
        if(count > noOfStudents){
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {2,1,3,4};
        int m = 2;

        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            sum += arr[i];
        }

        int left = max; int right = sum;
        int ans = -1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(isPossible(arr , mid , m)){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }
}








// optimized: (tc: O(log(range) * n)
// public class bookAllocationProblem {
//     public static boolean isValid(int[] arr , int maxAllowedPages , int numberOfStudents){
//         int countOfStudents = 1;
//         int pages = 0;
//         for(int i = 0; i < arr.length; i++){
//             if(arr[i] > maxAllowedPages){
//                 return false;  // meaning invalid, because there is a book with number of pages > maxAllowedPages.
//             }
//             if(arr[i] + pages <= maxAllowedPages){
//                 pages += arr[i];
//             }
//             else{
//                 countOfStudents++;
//                 pages = arr[i];
//             }
//         }
//         if(countOfStudents > numberOfStudents){  // meaning invalid
//             return false;
//         }
//         return true;  // meaning valid
//     }
//     public static void main(String[] args) {
//         int[] arr = {2,1,3,4};
//         int m = 2;

//         if(m > arr.length){
//             System.out.println(-1);
//             return;
//         }

//         int sum = 0;
//         for(int i = 0; i < arr.length; i++){
//             sum += arr[i];
//         }

//         int left = 0; int right = sum;
//         int ans = -1;
//         while(left <= right){
//             int mid = left + (right-left)/2;
//             if(isValid(arr , mid , m) == true){
//                 ans = mid;
//                 right = mid - 1;
//             }
//             else{
//                 left = mid + 1;
//             }
//         }
//         System.out.println(ans);
//     }
// }










// If countOfStudents exceeds numberOfStudents, that means we've used more students than available, which makes the allocation invalid.

// If countOfStudents is less than or equal to numberOfStudents, the allocation is still valid, because we haven’t exceeded the number of students available.