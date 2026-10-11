package linkedList;



// Flattening a LL

// a singly LL is given, with the usual val (data) and next, along with a child pointer. the child pointer points vertically downwards, whereas the next pointer points horizontally right.

// next means towards the right. child means downwards.











// brute force:
// check tc and sc on the tuf website.
// logic: put every single node (including all children) in an array. sort the array. convert the array to a vertical LL. return head of this vertical LL.
// import java.util.*;
// public class flattenLL {
//     public static class ListNode {
//         int val;
//         ListNode next;
//         ListNode child;

//         ListNode() {
//             val = 0;
//             next = null;
//             child = null;
//         }

//         ListNode(int data1) {
//             this.val = data1;
//             this.next = null;
//             this.child = null;
//         }

//         ListNode(int data1, ListNode next1, ListNode next2) {
//             this.val = data1;
//             this.next = next1;
//             this.child = next2;
//         }
//     }

//     public static ListNode convert(List<Integer> arr){
//         ListNode dummyNode = new ListNode(-1);
//         ListNode temp = dummyNode;

//         for(int i = 0; i < arr.size(); i++){
//             temp.child = new ListNode(arr.get(i));
//             temp = temp.child;
//         }

//         return dummyNode.child;
//     }

//     public ListNode flattenLinkedList(ListNode head){
//         List<Integer> arr = new ArrayList<>();
//         ListNode temp = head;
//         while(temp != null){
//             ListNode temp2 = temp;
//             while(temp2 != null){
//                 arr.add(temp2.val);
//                 temp2 = temp2.child;
//             }
//             temp = temp.next;
//         }

//         Collections.sort(arr);

//         ListNode flattenedHead = convert(arr); // this convert function converts array to LL. To a vertical LL, not a horizontal one like usual.

//         return flattenedHead;
//     }
// }


















// optimized: (tc: O(2n * m) , sc: O(1))
public class flattenLL{
    public static class ListNode {
        int val;
        ListNode next;
        ListNode child;

        ListNode() {
            val = 0;
            next = null;
            child = null;
        }

        ListNode(int data1) {
            this.val = data1;
            this.next = null;
            this.child = null;
        }

        ListNode(int data1, ListNode next1, ListNode next2) {
            this.val = data1;
            this.next = next1;
            this.child = next2;
        }
    }

    public ListNode merge(ListNode list1 , ListNode list2){
        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                temp.child = list1;
                temp = temp.child;
                list1 = list1.child;
            }
            else{
                temp.child = list2;
                temp = temp.child;
                list2 = list2.child;
            }

            temp.next = null;
        }

        if(list1 != null){
            temp.child = list1;
        }
        else{
            temp.child = list2;
        }

        return dummyNode.child;
    }

    public ListNode flattenLinkedList(ListNode head){
        if(head == null || head.next == null){ // going till we reach the head of the last vertical LL.
            return head;
        }

        ListNode mergedHead = flattenLinkedList(head.next);
        return merge(head , mergedHead);
    }
}