package linkedList;



// check if LL is palindrome or not

// leetcode 234





// brute force: (tc: O(n) , sc: O(n))
// import java.util.*;
// public class palindromeLL {
//     public static class ListNode{
//         int val;
//         ListNode next;
//         ListNode(int val){
//             this.val = val;
//             this.next = null;
//         }
//     }
//     public boolean isPalindrome(ListNode head) {
//         ArrayList<Integer> arr = new ArrayList<>();
//         ListNode temp = head;
//         while(temp != null){
//             arr.add(temp.val);
//             temp = temp.next;
//         }

//         int start = 0;
//         int end = arr.size()-1;
//         while(start < end){
//             if(!arr.get(start).equals(arr.get(end))){
//                 return false;
//             }
//             start++;
//             end--;
//         }
//         return true;
//     }
// }













// optimized: (tc: O(n) , sc: O(1))
// find mid. reverse the second half. compare 1st and 2nd half. if it is a palindrome, then 1st and 2nd half will be same, else not.
public class palindromeLL {
        public static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
    public static ListNode reverseLL(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        ListNode next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

        return head;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode second = reverseLL(slow.next);
        ListNode first = head;

        while(second != null){
            if(first.val != second.val){
                return false;
            }
            first = first.next;
            second = second.next;
        }
        return true;
    }
}









// or: (slight change in while loop condition. and sending slow to the reverse fucntion)
// public class palindromeLL {
//         public static class ListNode{
//         int val;
//         ListNode next;
//         ListNode(int val){
//             this.val = val;
//             this.next = null;
//         }
//     }
//     public static ListNode reverseLL(ListNode head){
//         ListNode prev = null;
//         ListNode curr = head;
//         ListNode next;

//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         head = prev;

//         return head;
//     }
//     public boolean isPalindrome(ListNode head) {
//         ListNode slow = head;
//         ListNode fast = head;

//         while(fast.next != null && fast.next.next != null){
//             fast = fast.next.next;
//             slow = slow.next;
//         }

//         ListNode second = reverseLL(slow.next);
//         ListNode first = head;

//         while(second != null){
//             if(first.val != second.val){
//                 return false;
//             }
//             first = first.next;
//             second = second.next;
//         }
//         return true;
//     }
// }