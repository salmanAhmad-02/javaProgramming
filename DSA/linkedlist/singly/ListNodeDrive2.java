package singly;

public class ListNodeDrive2 {
    public static void main(String[] args) {
        ListNode head = ListNode.build(20,40,10,30,50);

        System.out.println(head);
        DeleteNode.deleteNode(head);//passing head as argument to delete that node 
        System.out.println(head);
    }
}
