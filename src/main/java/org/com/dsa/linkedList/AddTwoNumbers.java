package org.com.dsa.linkedList;

public class AddTwoNumbers {
    public Node addTwoNumbers(Node l1, Node l2) {
        Node head = new Node();
        Node curr = head;
        int rem = 0;
        while(l1 != null || l2 != null){
            int data = rem;
            if(l1 != null){
                data+=l1.val;
                l1 = l1.next;
            }
            if(l2 != null){
                data+=l2.val;
                l2 = l2.next;
            }
            rem = 0 ;
            if(data >= 10){
                rem = data / 10;
                data = data % 10;
            }
            Node temp = new Node(data);
            curr.next = temp;
            curr = temp;
        }
        if(rem >0){
            curr.next = new Node(rem);
        }

        return head.next;
    }
}
