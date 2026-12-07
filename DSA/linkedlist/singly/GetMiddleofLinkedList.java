package singly;

public class GetMiddleofLinkedList {
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        
        ListNode head = ListNode.build(90,45,30,10,50);
        System.out.println(head);

        ListNode mid = middleNode(head);
        System.out.println(mid.val); //got 30 as middle 

    }
}
