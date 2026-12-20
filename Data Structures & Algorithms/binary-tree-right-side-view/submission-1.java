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
    public List<Integer> rightSideView(TreeNode root) {
        List<List<Integer>> result = new ArrayList();
        if(root==null)
        {
            return new ArrayList();
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty())
        {
            List<Integer> arr = new ArrayList();
            for(int i=queue.size();i>0;i--)
            {
                TreeNode n = queue.poll();
                arr.add(n.val);
                if(n.left!=null)
                {
                queue.offer(n.left);
                }
                if(n.right!=null)
                {
                queue.offer(n.right);
                }
            }
            result.add(arr);
        }
        List<Integer> rightsideview = new ArrayList();
        for(List<Integer> res :result)
        {
            rightsideview.add(res.get(res.size()-1));
        }
        return rightsideview;
    }
}
