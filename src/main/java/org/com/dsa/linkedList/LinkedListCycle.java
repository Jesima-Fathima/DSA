package org.com.dsa.linkedList;

import java.util.HashSet;
import java.util.Set;
public class LinkedListCycle {
    public boolean hasCycleSet(Node head) {
        Set<Node> set = new HashSet<>();
        while(head != null){
            if(set.contains(head)) return true;
            set.add(head);
            head = head.next;
        }
        return false;
    }

    public boolean hasCyclesFloyds(Node head){
        if(head == null) return false;
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) return true;
        }
        return false;
    }
}
