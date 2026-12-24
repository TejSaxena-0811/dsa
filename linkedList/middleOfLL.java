package linkedList;



// leetcode 876



public class middleOfLL {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void print(){
        if(head == null){
            System.out.println("LL is empty.");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // brute force: (tc: O(n + n/2) , sc: O(1))
    public void brute_printMiddleOfLL(){
        int size = 0;
        if(head == null){
            System.out.println("LL is empty.");
            return;
        }

        // step 1:
        Node temp = head;
        while(temp != null){
            size++;
            temp = temp.next;
        }

        // step 2:
        int mid = (size/2) + 1;
        temp = head; // bringing the temp pointer back to the beginning.

        while(temp != null){
            mid = mid - 1;
            if(mid == 0){
                break;
            }
            temp = temp.next;
        }
        System.out.println(temp.data);
        // return temp;
    }

    // optimized: (tc: O(n/2) , sc: O(1))
    // tortoise and hare algorithm | slow and fast pointer algorithm
    // logic: if a person p1 is moving at a speed x and covers distance d. and p2 moves at a speed 2x and covers distance 2d. so by the time p2 covers the distance d, p1 will be at the halfway point (middle).
    public void optimized_printMiddleOfLL(){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next; // increment by 2 places
            slow = slow.next; // increment by 1 place
        }
        System.out.println(slow.data);
    }
    public static void main(String[] args) {
        middleOfLL list = new middleOfLL();

        list.addFirst(6);
        list.addFirst(5);
        list.addFirst(4);
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);

        list.print();
        list.brute_printMiddleOfLL();
        list.optimized_printMiddleOfLL();
    }
}
