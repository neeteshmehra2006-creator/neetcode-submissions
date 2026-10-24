/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {

    public int Length(ListNode head1){
        ListNode temp = head1;
        int l = 0;
        while(temp != null){
            l++;
            temp = temp.next;
        }
        return l;
    }

    public int Length1(ListNode head){
       ListNode temp = head;
       int l = 0;
       while(temp != null){
        l++;
        temp = temp.next;
       }
       return l;
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

     int n = Length(list1); 
     int m = Length1(list2);

     int res[] = new int[n+m];
     int j = 0;

     while(list1 != null){
       res[j] = list1.val;
       j++;
       list1 = list1.next;
     }

     while(list2 != null){
       res[j] = list2.val;
       j++;
       list2 = list2.next;
     }
     
     Arrays.sort(res);

     ListNode dummy = new ListNode(0);
     ListNode ans = dummy;

     for(int i = 0; i<res.length; i++){
        ans.next = new ListNode(res[i]);
        ans = ans.next;
     }
     return dummy.next;
    }
}