package org.com.dsa.linkedList;

public class RemoveNthNodeFromEndOfList {
    public Node removeNthNode(Node head, int n){
        Node dummy = new Node(0);
        Node slow = dummy;
        Node fast = dummy;
        dummy.next = head;

        for(int i=0;i<=n;i++){
            fast = fast.next;
        }

        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }
}