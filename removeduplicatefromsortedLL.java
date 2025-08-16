import java.util.LinkedList;

public class removeduplicatefromsortedLL {

    //Node class for the linked list
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class LinkedList{
        Node head;

        public void removeDuplicate(){
            Node curr = head;
            while(curr != null && curr.next != null){
                if(curr.data == curr.next.data){
                    curr.next = curr.next.next;
                }else{
                    curr = curr.next;
                }
            }
        }

        public void add(int data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
            }else{
                Node curr = head;
                while(curr.next != null){
                    curr = curr.next;
                }
                curr.next = newNode;
            }
        }

        public void printList(){
            Node curr = head;
            while(curr != null){
                System.err.print(curr.data + " ");
                curr = curr.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(1);
        ll.add(2);
        ll.add(2);
        ll.add(3);
        System.out.println("original list:");
        ll.printList();

        ll.removeDuplicate();

        System.out.println("list after removing duplicates:");
        ll.printList();
    }
}