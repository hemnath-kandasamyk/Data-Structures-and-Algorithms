class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        
        TreeNode curr = root;
        TreeNode res = new TreeNode(val);

        while(curr != null){

            if(curr.val > val){
                if(curr.left == null){
                    curr.left = res;
                    return root;
                }
                else{
                    curr = curr.left;
                }
            }
            else{
                if(curr.right == null){
                    curr.right = res;
                    return root;
                }
                else{
                    curr = curr.right;
                }
            }
        }

        return res;
    }
}
