package singly;

public class AccesElementsForwaard {
    
    public static void accessForward(Node head){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.val+"\t");
            temp = temp.next;
        }
    }
}
