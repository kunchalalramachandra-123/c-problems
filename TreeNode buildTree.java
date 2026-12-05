

class Solution {
    int index;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        index = postorder.length - 1;

        for (int i = 0; i < inorder.length; i++)
            map.put(inorder[i], i);

        return build(inorder, postorder, 0, inorder.length - 1);
    }

    TreeNode build(int[] in, int[] post, int left, int right) {
        if (left > right) return null;

        int val = post[index--];
        TreeNode root = new TreeNode(val);

        int mid = map.get(val);

        root.right = build(in, post, mid + 1, right);
        root.left = build(in, post, left, mid - 1);

        return root;
    }
}
