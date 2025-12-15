import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {

    class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    Node root;

    void inOrder(Node node, ArrayList<Integer> res) {
        if (node == null) return;
        inOrder(node.left, res);
        res.add(node.data);
        inOrder(node.right, res);
    }

    void preOrder(Node node, ArrayList<Integer> res) {
        if (node == null) return;
        res.add(node.data);
        preOrder(node.left, res);
        preOrder(node.right, res);
    }

    void postOrder(Node node, ArrayList<Integer> res) {
        if (node == null) return;
        postOrder(node.left, res);
        postOrder(node.right, res);
        res.add(node.data);
    }

    ArrayList<ArrayList<Integer>> levelOrder(Node root) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int size = q.size();
            ArrayList<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node curr = q.poll();
                if (curr == null) continue;
                level.add(curr.data);
                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
            res.add(level);
        }
        return res;
    }

    int height(Node root) {
        if (root == null) return -1;
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    Node InsertNode(Node root, int data) {
        if (root == null) return new Node(data);
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            if (curr.left == null) {
                curr.left = new Node(data);
                return root;
            } else q.add(curr.left);
            if (curr.right == null) {
                curr.right = new Node(data);
                return root;
            } else q.add(curr.right);
        }
        return root;
    }

    Node deletion(Node root, int key) {
        if (root == null) return null;
        if (root.left == null && root.right == null) {
            if (root.data == key) return null;
            return root;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        Node keyNode = null;
        Node lastNode = null;
        while (!q.isEmpty()) {
            lastNode = q.poll();
            if (lastNode.data == key) keyNode = lastNode;
            if (lastNode.left != null) q.add(lastNode.left);
            if (lastNode.right != null) q.add(lastNode.right);
        }
        if (keyNode != null) {
            keyNode.data = lastNode.data;
            deleteDeepest(root, lastNode);
        }
        return root;
    }

    void deleteDeepest(Node root, Node delNode) {
        if (root == null || delNode == null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            if (curr.left != null) {
                if (curr.left == delNode) {
                    curr.left = null;
                    return;
                } else q.add(curr.left);
            }
            if (curr.right != null) {
                if (curr.right == delNode) {
                    curr.right = null;
                    return;
                } else q.add(curr.right);
            }
        }
    }

    void buildBST(int[] values) {
        root = null;
        for (int v : values) root = insertBSTNode(root, v);
    }

    private Node insertBSTNode(Node node, int key) {
        if (node == null) return new Node(key);
        if (key <= node.data) node.left = insertBSTNode(node.left, key);
        else node.right = insertBSTNode(node.right, key);
        return node;
    }

    void buildBalancedFromSorted(int[] sorted) {
        root = buildBalanced(sorted, 0, sorted.length - 1);
    }

    private Node buildBalanced(int[] arr, int l, int r) {
        if (l > r) return null;
        int mid = (l + r) / 2;
        Node node = new Node(arr[mid]);
        node.left = buildBalanced(arr, l, mid - 1);
        node.right = buildBalanced(arr, mid + 1, r);
        return node;
    }

    boolean isFull(Node r) {
        if (r == null) return true;
        if (r.left == null && r.right == null) return true;
        if (r.left != null && r.right != null) return isFull(r.left) && isFull(r.right);
        return false;
    }

    void buildFullTree() {
        root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
    }

    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        System.out.println("---- Вставки по уровню (1,2,3,4,5)");
        bt.root = bt.InsertNode(bt.root, 1);
        bt.root = bt.InsertNode(bt.root, 2);
        bt.root = bt.InsertNode(bt.root, 3);
        bt.root = bt.InsertNode(bt.root, 4);
        bt.root = bt.InsertNode(bt.root, 5);

        ArrayList<Integer> res = new ArrayList<>();
        bt.preOrder(bt.root, res);
        System.out.println("Прямой обход (preOrder): " + res);

        res.clear();
        bt.inOrder(bt.root, res);
        System.out.println("Центрированный обход (inOrder): " + res);

        res.clear();
        bt.postOrder(bt.root, res);
        System.out.println("Обратный обход (postOrder): " + res);
        System.out.println("Поуровневый обход (levelOrder): " + bt.levelOrder(bt.root));
        System.out.println("Высота дерева в ребрах: " + bt.height(bt.root));
        System.out.println("Полное дерево: " + bt.isFull(bt.root));

        System.out.println();
        System.out.println("Узел со значением 2 удалён");
        bt.root = bt.deletion(bt.root, 2);

        res.clear();
        bt.inOrder(bt.root, res);
        System.out.println("inOrder после удаления: " + res);
        System.out.println("levelOrder после удаления: " + bt.levelOrder(bt.root));

        System.out.println();
        System.out.println("---- Пример полного дерева высоты 3");
        bt.buildFullTree();

        res.clear();
        bt.preOrder(bt.root, res);
        System.out.println("preOrder: " + res);
        System.out.println("isFull: " + bt.isFull(bt.root));
        System.out.println("height: " + bt.height(bt.root));

        System.out.println();
        System.out.println("---- Построение BST из последовательности");
        int[] seq = {8, 3, 10, 1, 6, 14, 4, 7, 13};
        bt.buildBST(seq);
        res.clear();
        bt.inOrder(bt.root, res);
        System.out.println("inOrder (BST): " + res);

        System.out.println();
        System.out.println("----Сбалансированное дерево из отсортированного массива");
        int[] sorted = {1,2,3,4,5,6,7};
        bt.buildBalancedFromSorted(sorted);
        res.clear();
        bt.preOrder(bt.root, res);
        System.out.println("preOrder (balanced): " + res);

        System.out.println();
        System.out.println("----Поуровневые уровни текущего дерева");
        ArrayList<ArrayList<Integer>> levels = bt.levelOrder(bt.root);
        for (int i = 0; i < levels.size(); i++) {
            System.out.println("Уровень " + (i + 1) + ": " + levels.get(i));
        }
    }
}
