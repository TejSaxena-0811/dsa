package linkedList;




// merge 2 sorted lists
// leetcode 21





// brute force:
// import java.util.*;
// public class merge2SortedLists {
//     public static class ListNode{
//         int val;
//         ListNode next;
//         ListNode(int val){
//             this.val = val;
//             this.next = null;
//         }
//     }
//     public ListNode convertArrToLL(ArrayList<Integer> arr){
//         ListNode dummy = new ListNode(0);
//         ListNode pointer = dummy;

//         for(int i = 0; i < arr.size(); i++){
//             pointer.next = new ListNode(arr.get(i));
//             pointer = pointer.next;
//         }

//         return dummy.next;
//     }
//     public ListNode sortTwoLists(ListNode list1, ListNode list2) {
//         ArrayList<Integer> arr = new ArrayList<>();

//         while(list1 != null){
//             arr.add(list1.val);
//             list1 = list1.next;
//         }
//         while(list2 != null){
//             arr.add(list2.val);
//             list2 = list2.next;
//         }

//         Collections.sort(arr);

//         ListNode head = convertArrToLL(arr);

//         return head;
//     }
// }











// optimized: (tc: O(n1 + n2) , sc: O(1))
public class merge2SortedLists {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode pointer = dummy;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                pointer.next = list1;
                pointer = pointer.next;
                list1 = list1.next;
            }
            else{
                pointer.next = list2;
                pointer = pointer.next;
                list2 = list2.next;
            }
        }

        while(list1 != null){
            pointer.next = list1;
            pointer = pointer.next;
            list1 = list1.next;
        }
        while(list2 != null){
            pointer.next = list2;
            pointer = pointer.next;
            list2 = list2.next;
        }

        return dummy.next;
    }
}