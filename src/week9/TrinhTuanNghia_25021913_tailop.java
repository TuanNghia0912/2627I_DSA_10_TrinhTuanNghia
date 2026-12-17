package week9;
class TreeNode {
    int data;
    int parent;
    int firstChild;
    int nextSibling;

    public TreeNode(int data, int parent) {
        this.data = data;
        this.parent = parent;
        this.firstChild = -1;
        this.nextSibling = -1;
    }
}

class GeneralTree {
    private TreeNode[] nodes;
    private int size;

    public GeneralTree(int capacity) {
        nodes = new TreeNode[capacity];
        size = 0;
    }

    public int insertNode(int data, int parentIndex) {
        if (size >= nodes.length) {
            return -1;
        }

        int newNodeIndex = size++;
        nodes[newNodeIndex] = new TreeNode(data, parentIndex);

        if (parentIndex != -1 && parentIndex < size) {
            int childIndex = nodes[parentIndex].firstChild;
            if (childIndex == -1) {
                nodes[parentIndex].firstChild = newNodeIndex;
            } else {
                while (nodes[childIndex].nextSibling != -1) {
                    childIndex = nodes[childIndex].nextSibling;
                }
                nodes[childIndex].nextSibling = newNodeIndex;
            }
        }

        return newNodeIndex;
    }

    public int getParent(int nodeIndex) {
        if (nodeIndex < 0 || nodeIndex >= size) {
            return -1;
        }
        return nodes[nodeIndex].parent;
    }

    public int getFirstChild(int nodeIndex) {
        if (nodeIndex < 0 || nodeIndex >= size) {
            return -1;
        }
        return nodes[nodeIndex].firstChild;
    }

    public int getNextSibling(int nodeIndex) {
        if (nodeIndex < 0 || nodeIndex >= size) {
            return -1;
        }
        return nodes[nodeIndex].nextSibling;
    }


}
public class TrinhTuanNghia_25021913_tailop{
    public static void main(String[] args) {
        GeneralTree tree = new GeneralTree(10);

        int rootIndex = tree.insertNode(10, -1);
        int node1 = tree.insertNode(20, rootIndex);
        int node2 = tree.insertNode(30, rootIndex);
        int node3 = tree.insertNode(40, node1);
        int node4 = tree.insertNode(50, node1);
        int node5 = tree.insertNode(60, rootIndex);

        System.out.println("Parent cua node3: " + tree.getParent(node3));
        System.out.println("Con truong cua root: " + tree.getFirstChild(rootIndex));
        System.out.println("Em lien ke cua node1: " + tree.getNextSibling(node1));
        System.out.println("Em lien ke cua node2: " + tree.getNextSibling(node2));
    }
}