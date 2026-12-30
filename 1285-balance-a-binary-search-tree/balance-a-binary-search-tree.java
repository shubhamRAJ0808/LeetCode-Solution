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
    public TreeNode convert(ArrayList<Integer> arr, int low, int high){
        
        if(low>high) return null;
        int mid = (low+high)/2;
        TreeNode root = new TreeNode(arr.get(mid));
        root.left = convert(arr,low,mid-1);
        root.right = convert(arr,mid+1,high);
        return root;
    }
    public void inOrder(TreeNode root, ArrayList<Integer> arr){
        if(root == null) return;
        inOrder(root.left, arr);
        arr.add(root.val);
        inOrder(root.right,arr);
    }
    public TreeNode balanceBST(TreeNode root) {
        ArrayList<Integer> arr = new ArrayList<>();
        inOrder(root, arr);
        return convert(arr,0,arr.size()-1);
    }
}