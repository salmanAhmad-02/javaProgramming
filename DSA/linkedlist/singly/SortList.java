package singly;
/* 
148. Sort List

    Given the head of a linked list, return the list after sorting it in ascending order.

    Example 1:
        Input: head = [4,2,1,3]
        Output: [1,2,3,4]

    Example 2:
        Input: head = [-1,5,3,4,0]
        Output: [-1,0,3,4,5]

    Example 3:
        Input: head = []
        Output: []
    
    Constraints:
        The number of nodes in the list is in the range [0, 5 * 104].
        -105 <= Node.val <= 105
*/

public class SortList {
    public  static ListNode sortList(ListNode head){
        if(head == null || head.next == null){
            return head;
        }
        ListNode prev = head, slow = head, fast = head;
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        ListNode list1 = sortList(head);
        ListNode list2 = sortList(slow);
        return mergeTwoLists(list1, list2);
    }
    private static ListNode mergeTwoLists(ListNode l1, ListNode l2){
        ListNode merged = new ListNode(0);
        ListNode curr = merged;
        while(l1 != null && l2 != null){
            if(l1.val <= l2.val){
                curr.next = l1;
                l1 = l1.next;
                curr = curr.next;
            }
            else{
                curr.next = l2;
                l2 = l2.next;
                curr = curr.next;
            }
        }
        if(l1 != null){
            curr.next = l1;
        }
        if(l2 != null){
            curr.next = l2;
        }
        return merged.next;
    }
    public static void main(String[] args) {
        ListNode head = ListNode.build(78, 12,34,23,8,87,50);
        System.out.println(head);
        head = sortList(head);
        System.out.println(head);
    }
}
