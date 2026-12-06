package singly;

public class NodeDriver {
    public static void main(String[] args) {

        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(60);
        Node fivth = new Node(40);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fivth;

        // System.out.println(second);
        // ForwardTraverse.accessForward(head);
        // ForwardTraverse.accessForward2(head);

        //BackwardAccess.accessBackward(head);


        System.out.println(GetFirst.getFirst(head));
        System.out.println(GetLast.getLast(head));
        head = ClearLinkedList.clear(head);
        ForwardTraverse.accessForward(head);
    }

}
