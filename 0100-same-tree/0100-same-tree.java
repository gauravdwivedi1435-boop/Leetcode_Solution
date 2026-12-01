/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q){
          int[] arr={1};
          check(arr,p,q);
          return arr[0]==1;
    }
    public static void check(int[] arr, TreeNode p,TreeNode q){
        if (arr[0]==0) return;
        if(p==null && q==null)  {
            return;
        } 
        if(p==null || q==null) {
            arr[0]=0;
            return;
        }
        if(p.val!=q.val ){
            arr[0]=0;
            return ;
        }
        if(p.val==q.val){
        check(arr,p.left,q.left);
        check(arr,p.right,q.right);
        }
    }

}