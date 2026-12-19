package logicbuildingrevision;

public class LinkedListReversal {
    public static void main(String[] args){
        Node1 head = new Node1(10);
        head.next = new Node1(20);
        head.next.next = new Node1(30);
        head.next.next.next = new Node1(40);
        traverseLinkedList(head);
        System.out.println("");
        traverseLinkedList(reverseLinkedList(head));
    }

    private static void traverseLinkedList(Node1 head) {
        Node1 current = head;
        while(current!=null){
            System.out.print(current.getData()+" ");
            current=current.next;
        }
    }

    public static Node1 reverseLinkedList(Node1 head){
        Node1 current = head;
        Node1 prev = null;
        Node1 next = null;
        while(current!=null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}
