class Solution {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if(root == null) return null;

        if(p == q) return p;

        if(p == root || q == root) return root;

        boolean leftp = contains(root.left, p);
        boolean leftq = contains(root.left, q);

        if(leftp != leftq) return root;

        if(leftp) {
            return lowestCommonAncestor(root.left, p, q);
        }

        return lowestCommonAncestor(root.right, p, q);
    }

    public boolean contains(TreeNode root, TreeNode node) {

        if(root == null) return false;

        if(root == node) return true;

        return contains(root.left, node) ||
               contains(root.right, node);
    }
}