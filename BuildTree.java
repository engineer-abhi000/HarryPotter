import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BuildTree{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;

        public static Node buildTree(int node[]){
            idx++;
            if(node[idx] == -1){
                return null;
            }

            Node newNode = new Node(node[idx]);
            newNode.left = buildTree(node);
            newNode.right = buildTree(node);

            return newNode;
        }

        public static void preorderTraver(Node root){
            if(root == null){
                System.out.print("-1" + " ");
                return;
            }
            System.out.print(root.data + " ");
            preorderTraver(root.left);
            preorderTraver(root.right);
        }

        public static void InorderTraver(Node root){
            if(root == null){
                System.out.print("-1" + " ");
                return;
            }
            InorderTraver(root.left);
            System.out.print(root.data + " ");
            InorderTraver(root.right);
        }

        public static void levelOrder(Node root){
            if(root == null){
                return;
            }

            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while (!q.isEmpty()) {
                Node currNode = q.remove();
                if(currNode == null){
                    System.out.println();   
                    if(q.isEmpty()){
                        return;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currNode.data + " ");
                    if(currNode.left != null){
                        q.add(currNode.left);
                    }
                    if(currNode.right != null){
                        q.add(currNode.right);
                    }
                }
            }
        }

        public static int height(Node root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);

        int height = Math.max(lh, rh) + 1;
        return height;
    }

    public static int count(Node root){
        if(root == null){
            return 0;
        }

        int lc = count(root.left);
        int rc = count(root.right);

        int totalCount = lc + rc+ 1;
        return totalCount;
    }

    public static boolean getPath(Node root, int n, ArrayList<Node> path){
        if(root == null){
            return false;
        }
        path.add(root);

        if(root.data == n){
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if(foundLeft || foundRight){
            return true;
        }

        path.remove(path.size()-1);
        return false;
    }

    public static Node lowCommAnces(Node root, int n1, int n2){
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i=0;
        for( ;i<path1.size() && i<path2.size();i++){
            if(path1.get(i) != path2.get(i)){
                break;
            }
        }

        Node lca = path1.get(i-1);
        return lca;

    }

    public static boolean search(Node root,int n){
        if(root == null){
            return false;
        }

        if(root.data == n){
            return true;
        }

        boolean leftS = search(root.left, n);
        boolean rightS = search(root.right, n);

        if(leftS || rightS){
            return true;
        }

        return false;
    }

    public static int diameter(Node root){
        if(root == null){
            return 0;
        }

        int ld = diameter(root.left);
        int rd = diameter(root.right);
        int lh = height(root.left);
        int rh = height(root.right);
        int selfd = (lh + rh) +1;

        return Math.max(rd, Math.max(ld, selfd));
    } 

    }


    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        int node[] = {1, 2, 4, -1, -1, 5, -1 ,-1, 3, -1, 6, -1, -1};
        Node root = tree.buildTree(node);

        // System.out.println(root.data);
        // tree.preorderTraver(root);
        // tree.InorderTraver(root);
        // tree.levelOrder(root);
        // System.out.println(tree.height(root));
        // System.out.println(tree.count(root));
        System.out.println(tree.diameter(root));
        // System.out.println(tree.lowCommAnces(root, 4, 5).data);

        // System.out.println(tree.search(root, 7));
        // System.out.println(root.data);
    }
}