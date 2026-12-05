package singly;


public class Node {
    int val;
    Node next;

    static Node prev;

    Node(){}

    Node(int val){
        this.val = val;

        // if(prev != null){
        //     prev.next = this;
        // }
        // prev = this;
    }
    @Override
    public String toString() {
        return ""+val+"  "+next;
    }
}

