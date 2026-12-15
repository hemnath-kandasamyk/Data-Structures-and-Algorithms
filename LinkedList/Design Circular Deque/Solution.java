/*
641. Design Circular Deque
Approach : Linked List 
TC : O(1) , SC : O(K) -> K is the maximum deque capacity
*/
class MyCircularDeque {

    class Node{
        int val;
        Node next;
        Node prev;

        Node(int val){
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }

    Node head = null;
    Node tail = null;

    private int size = 0;
    private int maxsize = 0;

    public MyCircularDeque(int k) {
        this.head = null;
        this.tail = null;
        this.maxsize = k;
    }
    
    public boolean insertFront(int value) {
        
        if(size>=maxsize){
            return false;
        }
        size++;
        Node curr = new Node(value);
        if(head==null){

            head = curr;
            tail = curr;
        }
        else{

            curr.next = head;
            head.prev = curr;
            head = curr;
        }

        return true;
    }
    
    public boolean insertLast(int value) {

        if(size>=maxsize){
            return false;
        }

        size++;
        Node curr = new Node(value);

        if(tail==null){
            head = curr;
            tail = curr;
        }

        else{
            tail.next = curr;
            curr.prev = tail;
            tail = tail.next;
        }

        return true;
    }
    
    public boolean deleteFront() {
        
        if(head==null){
            return false;
        }
        size--;
        if(head.next == null){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        return true;
    }
    
    public boolean deleteLast() {
        
        if(tail == null){
            return false;
        }
        size--;
        if(tail.prev == null){
            tail = null;
            head = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }

        return true;
    }
    
    public int getFront() {
        if(head != null){
            return head.val;
        }
        return -1;
    }
    
    public int getRear() {
        if(tail != null){
            return tail.val;
        }
        return -1;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == maxsize;
    }
}
