package linkedList;




// reverse a linked list

// leetcode 206



public class reverse_a_LL {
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

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        
        tail.next = newNode;
        tail = newNode;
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


    // reversing a LL is done using 3 variables/pointers and 4 steps.
    // tc: O(n) , sc: O(1)
    public void reverse(){
        Node prev = null;  // variable 1
        Node curr = tail = head;  // variable 2
        Node next;  // variable 3

        while(curr != null){
            next = curr.next;  // step 1
            curr.next = prev;  // step 2
            prev = curr;  // step 3
            curr = next;  // step 4
        }
        head = prev; // after the loop finishes, curr becomes null, prev is pointing to the new head.
    }



    public static void main(String[] args) {
        reverse_a_LL list = new reverse_a_LL();

        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);

        list.print();
        list.reverse();
        list.print();
    }
}
