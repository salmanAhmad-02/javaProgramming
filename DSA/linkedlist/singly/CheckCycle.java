package singly;
/*
141. Linked List Cycle

    Given head, the head of a linked list, determine if the linked list has a cycle in it.
    There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the next pointer. 
    Internally, pos is used to denote the index of the node that tail's next pointer is connected to. Note that pos is not passed as a parameter.
    Return true if there is a cycle in the linked list. Otherwise, return false.

    Constraints:
        The number of the nodes in the list is in the range [0, 104].
        -105 <= Node.val <= 105

    pos is -1 or a valid index in the linked-list. 
*/

public class CheckCycle {
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args){

        ListNode n4 = new ListNode(40);
        ListNode n3 = new ListNode(30, n4);
        ListNode n2 = new ListNode(20, n3);
        ListNode n1 = new ListNode(10, n2);

        n4.next = n2; // cycle: 40 -> 20
        System.out.println(hasCycle(n1));// true


        // No cycle
        ListNode head = ListNode.build(10,20,30,50,30,20);
        System.out.println(hasCycle(head));// false
    }
}
