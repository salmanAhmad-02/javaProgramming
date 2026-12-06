package singly;

public class GetLast {
    public static int getLast(Node head){
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        return temp.val;
    }
}
