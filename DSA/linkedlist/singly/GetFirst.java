package singly;
public class GetFirst {
    public static int getFirst(Node head){
        if(head == null){
            throw new RuntimeException("Linked List is empty");
        }
        return head.val;
    }
}
