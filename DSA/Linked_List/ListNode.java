//This file is to provide an Definition for ListNode for other files 
package DSA.Linked_List;

class ListNode {
    int value;
    ListNode next;

    
    ListNode() {}

    
    ListNode(int val) {
        this.value = val;
    }

    
    ListNode(int val, ListNode next) {
        this.value = val;
        this.next = next;
    }
}
