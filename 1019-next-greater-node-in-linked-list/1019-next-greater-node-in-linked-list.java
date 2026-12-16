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
    public int[] nextLargerNodes(ListNode head) {
        Stack<Integer> st=new Stack<>();
        ListNode temp=head;
        int length=0;
        while(temp!=null){
            length++;
            ListNode temp_next=temp.next;
            int gret_val=0;
            while(temp_next!=null){
                if(temp.val<temp_next.val ){
                    gret_val=temp_next.val;
                    break;
                }
                temp_next=temp_next.next;
            }
            st.push(gret_val);
            temp=temp.next;
        }
        int[] arr=new int[st.size()];
        int len=st.size();
        for(int i=len-1;i>=0;i--){
            arr[i]=st.pop();
        }
        return arr;
    }
}