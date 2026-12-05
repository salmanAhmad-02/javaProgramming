package singly;

public class ForwardTraverse {
    
    public static void accessForward(Node head){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.val+"\t");
            temp = temp.next;
        }
    }
    //Using recursion
    public static void accessForward2(Node head){
        if(head == null){
            return;
        }
        System.out.print(head.val+"\t");
        accessForward2(head.next);
    }
}
