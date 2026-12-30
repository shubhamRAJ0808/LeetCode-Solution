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
    public void inOrder(TreeNode root, ArrayList<Integer> arr){
        if(root == null) return;
        inOrder(root.left, arr);
        arr.add(root.val);
        inOrder(root.right,arr);
    }
    public int getMinimumDifference(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        inOrder(root,ans);
        int diff = Integer.MAX_VALUE;
        for(int i=1;i<ans.size();i++){
            diff = Math.min(diff,ans.get(i)-ans.get(i-1));
        }
        return diff;
    }
}