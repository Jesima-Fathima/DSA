package org.com.dsa.linkedList;

public class MergeTwoList {
    public Node addTwoSortedList(Node listNode1 , Node listNode2){
        Node resultNode = new Node();
        Node curr = resultNode;
        while(listNode1 != null || listNode2 != null){
            if(listNode1 == null){
                curr.next = listNode2;
                break;
            }
            if(listNode2 == null){
                curr.next = listNode1;
                break;
            }
            int data;
            if(listNode1.val<=listNode2.val){
                data = listNode1.val;
                listNode1 = listNode1.next;
            }else{
                data = listNode2.val;
                listNode2 = listNode2.next;
            }
            Node temp = new Node(data);
            curr.next = temp;
            curr = temp;

        }
        return resultNode.next;
    }

    public Node addTwoSortedListUsingRecursion(Node listNode1 , Node listNode2){
        if(listNode1 == null) return listNode2;
        if(listNode2 == null) return listNode1;
        if(listNode1.val <= listNode2.val){
            listNode1.next = addTwoSortedListUsingRecursion(listNode1.next,listNode2);
            return listNode1;
        }else{
            listNode2.next = addTwoSortedListUsingRecursion(listNode1,listNode2.next);
            return listNode2;
        }
    }
}
