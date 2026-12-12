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
    // preorder = [1,2,3,4], inorder = [2,1,3,4]
    public TreeNode recursiveTraverse(int[] preorder, int[] currPO, int[] inorder, int startIO, int endIO){ // p, 0, i, 0, 3 // p, 1, i, 0, 0 // p, 2, i, 0, -1
        if(currPO[0]>=preorder.length || startIO > endIO) return null;

        int matchIndex=-1;
        for(int i=startIO; i<=endIO; i++){
            if(inorder[i]==preorder[currPO[0]]){
                matchIndex=i;
                break;
            }
        }
        if(matchIndex>=0){ // 1 // 0
            TreeNode root = new TreeNode(inorder[matchIndex]);
            currPO[0]++; // 1 // 2
            root.left = recursiveTraverse(preorder, currPO, inorder, startIO, matchIndex-1);
            root.right = recursiveTraverse(preorder, currPO, inorder, matchIndex+1, endIO);
            // if(root.left == null && root.right == null) currPO[0]--;
            return root;
        }


        return null;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return recursiveTraverse(preorder, new int[1], inorder, 0, inorder.length-1);
    }
}
