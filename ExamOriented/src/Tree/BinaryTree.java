package Tree;


import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;


public class BinaryTree {
    public static TreeNode MakeTree(int[] arr) {
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(arr[0]);
        q.add(root);
        int i = 1;
        while (!q.isEmpty()) {
            TreeNode temp = q.remove();
            if (i < arr.length && arr[i] != -1) {
                temp.left = new TreeNode(arr[i]);
                q.add(temp.left);
            }
            i++;
            if (i < arr.length && arr[i] != -1) {
                temp.right = new TreeNode(arr[i]);
                q.add(temp.right);
            }
            i++;


        }
        return root;
    }

    public static void display(TreeNode root) {
        if (root == null) return;
        display(root.left);
        System.out.print(root.val + " ");
        display(root.right);
    }

    public static void level(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode temp = q.remove();
            System.out.print(temp.val + " ");
            if (temp.left != null) q.add(temp.left);
            if (temp.right != null) q.add(temp.right);
        }
    }

    public static void preorder(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode temp = st.pop();
            System.out.print(temp.val + " ");
            if (temp.right != null) st.push(temp.right);
            if (temp.left != null) st.push(temp.left);
        }
    }

    public static void inorder(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        TreeNode node = root;
        while (node != null || (!st.isEmpty())) {
            if (node != null) {
                st.push(node);
                node = node.left;
            } else {
                node = st.pop();
                System.out.print(node.val + " ");
                node = node.right;
            }
        }

    }

    //using two stack and with space complexity O(2n) and time complexity O(3n)
    //another solution you can do this for convert it into 1 stack store it in some array or arraylist and then
    // reverse this
    public static void postOrder(TreeNode root){
        Stack<TreeNode> st1 = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();
        st1.add(root);
        while (!st1.isEmpty()){
            TreeNode temp = st1.pop();
            st2.add(temp);
            if(temp.left!=null) st1.add(temp.left);
            if(temp.right!=null) st1.add(temp.right);
        }
        while (!st2.isEmpty()){
            System.out.print(st2.pop().val+" ");
        }

    }


    private static void runTestCase(int testNum, String name, int[] arr) {
        System.out.println("==========================================");
        System.out.println("Test " + testNum + ": " + name);
        TreeNode root = MakeTree(arr);

        System.out.print("display (recursive inorder): ");
        display(root);
        System.out.println();

        System.out.print("level (BFS)                : ");
        level(root);
        System.out.println();

        System.out.print("preorder (iterative)       : ");
        preorder(root);
        System.out.println();

        System.out.print("inorder (iterative)        : ");
        inorder(root);
        System.out.println();

        System.out.print("postOrder (two stacks)     : ");
        postOrder(root);
        System.out.println();
    }

    public static void main(String[] args) {
        // Test 1: Standard tree with missing right child on node 2 and missing left child on node 3
        runTestCase(1, "Mixed children with -1", new int[]{1, 2, 3, 4, -1, 5, 6});

        // Test 2: Full binary tree
        runTestCase(2, "Full binary tree", new int[]{10, 5, 15, 2, 7, 12, 20});

        // Test 3: Left-skewed chain
        runTestCase(3, "Left-skewed tree", new int[]{1, 2, -1, 3, -1, 4, -1});

        // Test 4: Single-node tree
        runTestCase(4, "Single node", new int[]{42});
    }
}