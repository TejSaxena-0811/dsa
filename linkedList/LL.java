package linkedList;



// intro to LL


public class LL {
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
    public static int size;

    // addFirst
    public void addFirst(int data){
        Node newNode = new Node(data); // step1: create new node
        size++;

        if(head == null){ // checking if head is empty.
            head = tail = newNode;
            return;
        }

        newNode.next = head; // step2: newNode's next points to head.
        head = newNode; // step3: newNode becomes the new head.
    }

    // addLast
    public void addLast(int data){
        Node newNode = new Node(data); // step1
        size++;

        if(head == null){ // checking if head is empty.
            head = tail = newNode;
            return;
        }

        tail.next = newNode; // step2
        tail = newNode; // step3
    }

    // print LL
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

    // add in middle
    public void addInMiddle(int idx , int data){
        if(idx == 0){
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while(i < idx-1){
            temp = temp.next;
            i++;
        }

        // i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // java has a "garbage collector" that helps in deletion of LL nodes. in c++, we have to manually "free" those deleted nodes to actually delete them, but java does it automatically.

    // remove first
    public void removeFirst(){
        if(size == 0){
            System.out.println("LL is empty.");
            return;
        }
        else if(size == 1){
            head = tail = null;
            size--;
            return;
        }
        head = head.next;
        size--;
    }

    // remove last
    public void removeLast(){
        if(size == 0){
            System.out.println("LL is empty.");
            return;
        }
        else if(size == 1){
            head = tail = null;
            size--;
            return;
        }

        // prev: i = size-2
        Node prev = head;
        for(int i = 0; i < size-2; i++){
            prev = prev.next;
        }

        prev.next = null;
        tail = prev;
        size--;
    }

    // search (iterative search | linear search)
    public int search(int key){
        Node temp = head;
        int idx = 0;
        while(temp != null){
            if(temp.data == key){
                return idx;
            }
            temp = temp.next;
            idx++;
        }
        return -1;
    }

    public static void main(String[] args) {
        LL list = new LL(); // list is an object of the LL class.
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        list.addLast(4);
        list.addInMiddle(2 , 9);
        list.print();

        // System.out.println(list.size);

        list.removeFirst();

        list.print();

        list.removeLast();

        list.print();

        System.out.println(list.search(3));
        System.out.println(list.search(55));
    }
}
