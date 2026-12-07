package singly;

public class ListNodeDriver1 {
    public static void main(String[] args){

        ListNode head = ListNode.build(10,20,40,30,50);

        System.out.println(head);
        
        ListNode newHead = ReverseLinkedList.reverseList(head);

        System.out.println(newHead);
        
    }
}
