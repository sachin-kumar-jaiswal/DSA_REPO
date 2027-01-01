class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        traverse(root, result);
        return result;
    }

    private void traverse(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        traverse(node.left, result);   // 1. Visit left subtree
        result.add(node.val);          // 2. Visit current node
        traverse(node.right, result);  // 3. Visit right subtree
    }
}