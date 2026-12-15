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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] arr={-1,-1};
        int min_distance=-1;
        int max_distance=-1;
        ListNode temp=head;
        int crit_1=-1;
        int crit_2=-1;
        int length=0;
        while(temp.next.next!=null){
            length++;
            if(temp.val>temp.next.val &&temp.next.next.val>temp.next.val ||
            temp.val<temp.next.val &&temp.next.next.val<temp.next.val){
                if(crit_1==-1 && crit_2==-1){
                    crit_1=length;
                }
                else if(crit_1!=-1 && crit_2==-1){
                    crit_2=length;
                    max_distance=crit_2-crit_1;
                    min_distance=crit_2-crit_1;
                }
                else if (crit_1!=-1 && crit_2!=-1){
                    crit_1=crit_2;
                    crit_2=length;
                    
                    max_distance = max_distance + (crit_2 - crit_1);
                    
                    if (crit_2 - crit_1 < min_distance) {
                        min_distance = crit_2 - crit_1;
                    }
                   
                    
                }
            }
            temp=temp.next;
        }
        arr[0]=min_distance;
        arr[1]=max_distance;
        return arr;
        
    }
}