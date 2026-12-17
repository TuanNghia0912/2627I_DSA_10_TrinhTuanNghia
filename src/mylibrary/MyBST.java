package mylibrary;

import java.util.Comparator;

public class MyBST <Key extends Comparable<Key>, Value>  {
     private Node root;

     private class Node{
         private Key key;
         private Value val;
         private Node left;
         private Node right;
         private int size;

         public Node(Key key, Value val, int size) {
             this.key = key;     // "this.key" là biến của Node, "key" là tham số truyền vào
             this.val = val;
             this.size = size;
             // left, right tự động là null
         }
     }

    public int size() {
        return size(root);
    }

    // Số nút trong cây con gốc x
    private int size(Node x) {
        if (x == null) return 0;   // cây rỗng thì có 0 nút
        return x.size;             // ngược lại: đọc giá trị đã lưu sẵn
    }

    public Value get(Key key){
         return get(root, key);
    }
    public Value get(Node curRoot, Key key){
         if (curRoot == null)return null;
         if (curRoot.key.compareTo(key) == 0)return curRoot.val;
         if (curRoot.key.compareTo(key) > 0)return get(curRoot.left, key);
         return get(curRoot.right, key);
    }

    public void put(Key key, Value val){
         root = put(root, key, val);
    }
    public Node put(Node curRoot, Key key, Value val){
         // put return root of the current node, if currently null, create new node and return it
         //else return itself
         if (curRoot == null)return new Node(key, val, 1);
         int cmp = curRoot.key.compareTo(key);
         if (cmp > 0){
             curRoot.left = put(curRoot.left, key, val);
         }
         if (cmp < 0){
             curRoot.right = put(curRoot.right, key, val);
         }
         if (cmp == 0){
             curRoot.val = val;
         }
        curRoot.size = 1 + size(curRoot.left) + size(curRoot.right);
         return curRoot;
    }
    public Node minNodeInSubtreeOf(Node curRoot){
        if (curRoot.left != null)return minNodeInSubtreeOf(curRoot.left);
        return curRoot;
    }
    public Node deleteMin(Node curRoot){
        if (curRoot.left == null){
            return curRoot.right;
        }
        curRoot.left = deleteMin(curRoot.left);
        curRoot.size = 1 + size(curRoot.left) + size(curRoot.right);
        return curRoot;
    }
    public void delete(Key key){
         root  = delete (root, key);
    }

    public Node delete(Node curRoot, Key key){
        if (curRoot == null)return null;
        int cmp = curRoot.key.compareTo(key);
        if (cmp > 0){
            curRoot.left = delete(curRoot.left, key);
        }
        if (cmp < 0){
            curRoot.right = delete(curRoot.right, key);
        }
        if (cmp == 0){
            if (curRoot.left == null){
                return curRoot.right;
            }
            if (curRoot.right == null){
                return curRoot.left;
            }
            Node minn = minNodeInSubtreeOf(curRoot.right);
            minn.right = deleteMin(curRoot.right);
            minn.left = curRoot.left;
            curRoot = minn;
        }
        curRoot.size = 1 + size(curRoot.left) + size(curRoot.right);
        return curRoot;
    }
}
