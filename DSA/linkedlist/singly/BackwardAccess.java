package singly;

public class BackwardAccess {
    public static void accessBackward(Node head){
        if(head == null)
            return;
        accessBackward(head.next);
        System.out.print(head.val+"\t");        
    }
}
