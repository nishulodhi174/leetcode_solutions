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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {

        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        addList(l1,root1);
        addList(l2,root2);

        if(l1.size() != l2.size()) return false;

        for(int i=0;i<l1.size();i++){
            if(!(l1.get(i).equals(l2.get(i)))) return false;
        }

        return true;        
    }

    public void addList(List<Integer> list , TreeNode root){
        if(root == null) return;
        if(root.left == null && root.right == null){
            list.add(root.val);
            return ;
        }

        addList(list, root.left);
        addList(list,root.right);
    }
}