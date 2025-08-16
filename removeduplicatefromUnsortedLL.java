import java.util.*;
public class removeduplicatefromUnsortedLL {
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
            Node  curr = head;
            while(curr != null){
                Node temp = curr;
                while(temp.next != null){
                    if(curr.data == temp.next.data){
                        //delete the Node
                        temp.next = temp.next.next;
                    }else{

                        temp = temp.next;
                    }
                    
                }
                curr = curr.next;
            }
        }

        public void removeDuplicateUsingHashset(){
            Hash_Set<Integer> seen = new Hash_Set<>();
            Node curr = head;
            Node prev = null;
            while(curr != null){
                if(seen.contains(curr.data)){
                    prev.next = curr.next;
                }
                else{
                    seen.add(curr.data);
                    prev = curr;
                }
                curr = curr.next;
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
                System.out.print(curr.data + " ");
                curr = curr.next;
            }
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(4);
        ll.add(2);
        ll.add(5);
        ll.add(4);
        ll.add(2);
        ll.add(2);
        
        System.out.println("original list:");
        ll.printList();

        ll.removeDuplicateUsingHashset();

        System.out.println("list after removing duplicates:");
        ll.printList();
    }
}