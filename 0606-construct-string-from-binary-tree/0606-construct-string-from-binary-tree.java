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
    public String solve(TreeNode root, StringBuilder sb){
        if(root == null) return sb.toString();
        
        
        sb.append(root.val);
        if(root.left == null && root.right != null){
            sb.append("()");
        }
        if(root.left != null){
            sb.append("(");
            solve(root.left, sb);
            sb.append(")");
        }
        if(root.right != null){
            sb.append("(");
            solve(root.right, sb);
            sb.append(")");
        }
        return sb.toString();
    }
    public String tree2str(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        return solve(root, sb);
        // String str = solve(root, sb);
        // StringBuilder ans = new StringBuilder();
        // for(int i=0;i<str.length();){
        //     if(str.charAt(i)=='(' && str.charAt(i+1) == ')'){
        //         i+=2;
        //     }else{
        //         ans.append(str.charAt(i));
        //         i++;
        //     }
        // }
        // return ans.toString();
    }
}