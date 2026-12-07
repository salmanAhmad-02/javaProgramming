package singly;
/*
203. Remove Linked List Elements

    Given the head of a linked list and an integer val, remove all the nodes of the linked list that has Node.val == val, and return the new head.

    Example 1:
        Input: head = [1,2,6,3,4,5,6], val = 6
        Output: [1,2,3,4,5]

    Example 2:
        Input: head = [], val = 1
        Output: []

    Example 3:
        Input: head = [7,7,7,7], val = 7
        Output: []

    Constraints:
        The number of nodes in the list is in the range [0, 104].
        1 <= Node.val <= 50
        0 <= val <= 50 
*/

public class RemoveElement {
    public static ListNode removeElements(ListNode head, int val){

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode current = dummy;
        while(current.next != null){
            if(current.next.val == val){
                current.next = current.next.next;
            }
            else{
                current = current.next;
            }
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode list1 = ListNode.build(20,12,21,23,35,45,50);
        ListNode list2 = ListNode.build(20,20,20,20,35,45,50);
        ListNode list3 = ListNode.build(20,12,21,23,35,45,12);

        ListNode op1 = removeElements(list1, 35);   //will remove nodes where val is 35 
        ListNode op2 = removeElements(list2, 20);   //will remove nodes where val is 20 
        ListNode op3 = removeElements(list3, 12);   //will remove nodes where val is 12 

        System.out.println("\nInput: "+list1);      // [ 20 -> 12 -> 21 -> 23 -> 45 -> 50 -> null]
        System.out.println("Output : "+op1);        // [20 -> 12 -> 21 -> 23 -> 45 -> 50 -> null]

        System.out.println("\nInput : "+list2);     // [20 -> 20 -> 20 -> 20 -> 35 -> 45 -> 50 -> null]
        System.out.println("Output : "+op2);        // [ 35 -> 45 -> 50 -> null]

        System.out.println("\nInput : "+list3);     // [20 -> 21 -> 23 -> 35 -> 45 -> null]
        System.out.println("Output : "+op3+"\n");   // [ 20 -> 21 -> 23 -> 35 -> 45 -> null]
    }
}
