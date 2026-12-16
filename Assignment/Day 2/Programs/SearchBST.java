class Node {
    int data;
    Node l, r;
    Node(int data) {
        this.data = data;
    }
}
public class SearchBST {
    static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.l, key);
        } else {
            return search(root.r, key);
        }
    }
    public static void main(String[] args) {
        Node ro = new Node(50);
        ro.l = new Node(30);
        ro.r = new Node(70);
        ro.l.l = new Node(20);
        ro.l.r = new Node(40);
        ro.r.l = new Node(60);
        ro.r.r = new Node(80);
        int key = 100;
        if (search(ro, key)) {
            System.out.println(key + " found.");
        } else {
            System.out.println(key +" not found.");
        }
    }
}
