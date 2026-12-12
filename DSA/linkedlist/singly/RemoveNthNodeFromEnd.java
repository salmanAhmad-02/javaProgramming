package singly;
/* 
19. Remove Nth Node From End of List

    Given the head of a linked list, remove the nth node from the end of the list and return its head.

    Example 1:
        Input: head = [1,2,3,4,5], n = 2
        Output: [1,2,3,5]

    Example 2:
        Input: head = [1], n = 1
        Output: []

    Example 3:
        Input: head = [1,2], n = 1
        Output: [1]
    
    Constraints:
        The number of nodes in the list is sz.
        1 <= sz <= 30
        0 <= Node.val <= 100
        1 <= n <= sz
*/

class RemoveNthNodeFromEnd{
    public static ListNode removeNthFromEnd(ListNode head, int n){
        ListNode fast = head, slow = head;
        for(int i = 1; i <= n; i++){
            fast = fast.next;
        }
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        if(fast == null ){
            head = head.next;
        }
        else{
            slow.next = slow.next.next;
        }
        return head;
    }
    public static void main(String[] args) {

        ListNode head = ListNode.build(23,45,35,67,54); //total 5 nodes 
        System.out.println(head);

        head = removeNthFromEnd(head, 3); //35 should be removed
        System.out.println(head); // removed 
        
        ListNode list2 = ListNode.build(23);
        System.out.println(list2);

        list2 = removeNthFromEnd(list2, 1);
        System.out.println(list2);
    }
}