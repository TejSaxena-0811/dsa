package binarySearch;


// floor: largest number in the array <= x
// ceil: smallest number in the array >= x ... this is just lower bound! :)
// example: arr = [10,20,30,40,50] , x = 25. So, floor = 20 , ceil = 30.
// so if x is the target, floor will be the nearest smallest number compared to the target (to the left, as array is sorted), and ceil will be the nearest greatest number compared to the target (to the right).



// ceil is exactly same as lower bound.

// floor
// public class floor_and_ceil {
//     public static void main(String[] args) {
//         int[] arr = {10,20,30,40,50};
//         int x = 25;
//         int n = arr.length;

//         int left = 0; int right = n-1;
//         int ans = -1;

//         while(left <= right){
//             int mid = left + (right-left)/2;
//             if(arr[mid] <= x){
//                 ans = arr[mid];
//                 left = mid + 1;
//             }
//             else{
//                 right = mid - 1;
//             }
//         }
//         System.out.println(ans);
//     }
// }






public class floor_and_ceil {
    public static void main(String[] args) {
        int[] arr = {10,20,20,20,30,40,50};
        int x = 20;
        int n = arr.length;

        int left = 0; int right = n-1;
        int floor = -1;
        int ceil = -1;

        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] <= x){
                floor = mid;
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }

        left = 0;
        right = n-1;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(arr[mid] >= x){
                ceil = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        System.out.println(floor + " and " + ceil);
    }
}