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
    public TreeNode sortedArrayToBST(int[] nums) {
        return sortt(nums,0,nums.length-1);
    }

    public TreeNode sortt(int[] root,int left,int right){
        if (left > right) return null;
        int mid=left+(right-left)/2;
        TreeNode ok=new TreeNode(root[mid]);

        ok.left=sortt(root,left,mid-1);
       ok.right=sortt(root,mid+1,right);

        return ok;
    }
}
