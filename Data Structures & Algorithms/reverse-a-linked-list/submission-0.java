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

    public int Length(ListNode head){
        int l = 0;
        while(head != null){
            l++;
            head = head.next;
        }
        return l;
    }
    public ListNode reverseList(ListNode head) {
      ListNode temp = head;
      int n = Length(head);
      int arr[] = new int[n];
      int j = 0;

      while(temp != null){
        arr[j] = temp.val;
        j++;
        temp = temp.next;
      }
      int low = 0;
      int high = n-1;
      
      while(low < high){
        int tem = arr[low];
        arr[low] = arr[high];
        arr[high] = tem;
        low++;
        high--;
      }
      
      ListNode dummy = new ListNode(0);
      ListNode res = dummy;

      for(int i = 0; i<n; i++){
        res.next = new ListNode(arr[i]);
        res = res.next;
      }
      return dummy.next;
    }
}
