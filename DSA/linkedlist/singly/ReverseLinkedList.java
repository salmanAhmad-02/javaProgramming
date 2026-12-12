package singly;
/*
206. Reverse Linked List 
    Given the head of a singly linked list, reverse the list, and return the reversed list.

    Example 1:
        Input: head = [1,2,3,4,5]
        Output: [5,4,3,2,1]

    Example 2:
        Input: head = [1,2]
        Output: [2,1]

    Example 3:
        Input: head = []
        Output: []
    
    Constraints:
        The number of nodes in the list is the range [0, 5000].
        -5000 <= Node.val <= 5000
*/

public class ReverseLinkedList {

    //Recursive Approach
    public static ListNode reverseList(ListNode head){
        if(head == null || head.next == null){
            return head;
        }
        ListNode newHead = reverseList(head.next);
        ListNode front = head.next;
        front.next = head;
        head.next = null;

        return newHead;
    }

    //Iterative Approach
    public static ListNode reverseList2(ListNode head){
        ListNode prev = null, curr = head, next = head;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
        return head;
    }
    public static void main(String[] args) {
        ListNode head = ListNode.build(12,23,34,45,10);
        System.out.println(head);

        head = reverseList(head);// reverse 
        System.out.println(head);

        head = reverseList2(head);// reversse back to original form
        System.out.println(head);
    }
}
