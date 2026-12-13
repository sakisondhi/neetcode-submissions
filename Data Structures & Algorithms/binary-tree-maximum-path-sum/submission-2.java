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
    long maxUntilNow = Integer.MIN_VALUE;
    int traverse(TreeNode root){
        if(root==null) return 0;
        
        int leftVal = Math.max(0, traverse(root.left));
        int rightVal = Math.max(0, traverse(root.right));

        maxUntilNow = Math.max(maxUntilNow, leftVal+rightVal+root.val);

        // if(Math.max(leftVal, rightVal)<=0) return root.val;     
        // return Math.max(root.val, root.val + Math.max(leftVal, rightVal));

         return root.val + Math.max(leftVal, rightVal);
    }
    public int maxPathSum(TreeNode root) {
        
        traverse(root);
        return (int)maxUntilNow;

    }
}
