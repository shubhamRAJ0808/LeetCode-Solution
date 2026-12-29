class Solution {

    static class Twin{
        long max;
        long min;

        Twin(long max, long min){
            this.max = max;
            this.min = min;
        }
    }

    boolean flag;

    public boolean isValidBST(TreeNode root){
        flag = true;
        maxMin(root);
        return flag;
    }

    public Twin maxMin(TreeNode root){

        if(root == null){
            return new Twin(Long.MIN_VALUE, Long.MAX_VALUE);
        }

        Twin left = maxMin(root.left);
        Twin right = maxMin(root.right);

        long max = Math.max(root.val, Math.max(left.max, right.max));

        long min = Math.min(root.val, Math.min(left.min, right.min));

        if(root.val <= left.max) flag = false;

        if(root.val >= right.min) flag = false;

        return new Twin(max,min);
    }
}