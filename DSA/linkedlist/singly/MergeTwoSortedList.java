package singly;
/* 
21. Merge Two Sorted Lists

    You are given the heads of two sorted linked lists list1 and list2.

    Merge the two lists into one sorted list. The merged list must contain all the original nodes, 
    with their links rearranged so that the values are in non-decreasing order.

    Return the head of the merged linked list.

    Example 1:
        Input: list1 = [1,2,4], list2 = [1,3,4]
        Output: [1,1,2,3,4,4]

    Example 2:
        Input: list1 = [], list2 = []
        Output: []

    Example 3:
        Input: list1 = [], list2 = [0]
        Output: [0]
    
    Constraints:
        The number of nodes in both lists is in the range [0, 50].
        -100 <= Node.val <= 100
        Both list1 and list2 are sorted in non-decreasing order.
*/
public class MergeTwoSortedList {

    public  static ListNode mergeTwoLists(ListNode l1, ListNode l2){
        ListNode mergedList = new ListNode(-1);
        ListNode curr = mergedList;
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
        return mergedList.next;
    }
    public static void main(String[] args){

        ListNode list1 = ListNode.build(10,23,34,37);
        ListNode list2 = ListNode.build(8, 15, 29, 37, 45, 67,70);

        System.out.println("List 1 : "+list1);
        System.out.println("List 2 : "+list2);

        ListNode merged = mergeTwoLists(list1, list2);
       
        System.out.println("Merged List : "+merged);

    }
}
