package singly;
/**
 * ListNode
 * this class is given by leetcode to solve leetcode problems
 */
public class ListNode{
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val){
        this.val = val;
    }
    ListNode(int val, ListNode next){
        this.val = val; this.next = next; 
    }
    
    //helper method to build a linked list
    public static ListNode build(int... nums) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int n : nums) {
            curr.next = new ListNode(n);
            curr = curr.next;
        }
        return dummy.next;
    }
    //for test 
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode curr = this;
        while (curr != null) {
            sb.append(curr.val).append(" -> ");
            curr = curr.next;
        }
        sb.append("null");
        return sb.toString();
    }
}
