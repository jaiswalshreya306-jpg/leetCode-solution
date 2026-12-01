class Solution {
    private ListNode currNode;

    public TreeNode sortedListToBST(ListNode head) {
        int length = 0;
        ListNode temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }

        this.currNode = head;
        return build(0, length - 1);
    }

    private TreeNode build(int left, int right) {
        if (left > right || this.currNode == null) {
            return null;
        }

        int mid = left + (right - left) / 2;

        TreeNode leftChild = build(left, mid - 1);

        TreeNode root = new TreeNode(this.currNode.val);
        this.currNode = this.currNode.next;
        root.left = leftChild;

        root.right = build(mid + 1, right);
        return root;
    }
}