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
//  */

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();
        DFS(root,0,res);
        return res;
    }
    void DFS(TreeNode node,int level,List<List<Integer>> result){
        if(node==null) return;

        if(result.size()==level){
            result.add(new ArrayList<>());
        }
        result.get(level).add(node.val);
        DFS(node.left,level+1,result);
        DFS(node.right,level+1,result);
    }
}


// class Solution {
//     public List<List<Integer>> levelOrder(TreeNode root) {
//         List<List<Integer>> res = new ArrayList<>();
//         if (root == null)
//             return res;

//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.offer(root);

//         while (!queue.isEmpty()) {
//             int listsize = queue.size();
//             List<Integer> currlevel = new ArrayList<>();

//             for (int i = 0; i < listsize; i++) {
//                 TreeNode curr = queue.poll();
//                 currlevel.add(curr.val);

//                 if (curr.left != null) {
//                     queue.offer(curr.left);
//                 }
//                 if (curr.right != null) {
//                     queue.offer(curr.right);
//                 }
//             }
//             res.add(currlevel);

//         }
//         return res;
//     }
// }
