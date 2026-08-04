package org.com.dsa.linkedList;

public class ReverseLinkedList {
    public Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextTemp = curr.next;     // store next
            curr.next = prev;              // reverse
            prev = curr;                  // move prev
            curr = nextTemp;              // move curr
        }

        return prev;
    }

    public Node reverseListRecursive(Node head) {
    if (head == null || head.next == null) {
        return head;
    }

    Node newHead = reverseListRecursive(head.next);

    head.next.next = head; // reverse link
    head.next = null;      // set next to null

    return newHead;
}
}
