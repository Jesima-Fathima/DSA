package org.com.dsa.linkedList;

public class CrudOperation {
    public Node headNode = null;

    public Node createNode(){
        Node root = null;
        for(int i=1;i<=10;i++){
            if(root == null){
                root = new Node(i);
                headNode = root;
            }
            else {
                Node temp = new Node(i);
                root.next = temp; 
                root = temp;
            }
        }
        return headNode;
    }

    public void displayNodeValues(Node headNode){
        Node temp = headNode;
        while(temp != null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("New Line");
    }

    public void updateNodeValues(){
        Node temp = headNode;
        while(temp != null){
            if(temp.val % 2 == 0){
                temp.val = 0;
            }
            temp = temp.next ;
        }
    }

    public void deleteZeroNodes(){
        Node dummy = new Node (-1);
        Node prev = dummy;
        Node curr = headNode;
        while(curr != null){
            if(curr.val == 0){
                prev.next = curr.next;
            }else{
                prev.next = curr;
                prev = curr;
            }
            curr = curr.next ;
        }
        headNode = dummy.next;
    }

    public static Node createSortedList(int n , int mod){
        Node head = new Node();
        Node root = head;
        for(int i=1;i<=n;i++){
            if(i % mod == 0){
                Node temp = new Node(i);
                root.next = temp;
                root = temp;
            }
        }
        return head.next;
    }
    
}
