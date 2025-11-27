// Cores possíveis para os nós
enum Color {
    RED, BLACK
}

// Classe que representa um Nó da Árvore Rubro-Negra
class Node {
    int data;
    Color color;
    Node parent; 
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.color = Color.RED; 
        this.parent = null;
        this.left = null;
        this.right = null;
    }
}

class RedBlackTree {
    private Node root;

    // Construtor
    public RedBlackTree() {
        this.root = null; 
    }
    
    private void leftRotate(Node x) {
        Node y = x.right; 
        
        x.right = y.left;
        if (y.left != null) {
            y.left.parent = x;
        }

        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y; 
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y; 
        }

        y.left = x;
        x.parent = y;
    }
    // 


    
    private void rightRotate(Node y) {
        Node x = y.left; 

        y.left = x.right;
        if (x.right != null) {
            x.right.parent = y;
        }

 
        x.parent = y.parent;
        if (y.parent == null) {
            this.root = x;
        } else if (y == y.parent.left) {
            y.parent.left = x; 
        } else {
            y.parent.right = x; 
        }

        x.right = y;
        y.parent = x;
    }

    public void insert(int data) {
        Node newNode = new Node(data);
        Node current = this.root;
        Node parent = null;

        while (current != null) {
            parent = current;
            if (newNode.data < current.data) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        newNode.parent = parent;
        if (parent == null) {
            this.root = newNode;
        } else if (newNode.data < parent.data) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        insertFixup(newNode);
    }
    

    private void insertFixup(Node z) {
        while (z != this.root && z.parent.color == Color.RED) {
            if (z.parent == z.parent.parent.left) {
                Node uncle = z.parent.parent.right; 
                if (uncle != null && uncle.color == Color.RED) {
                    z.parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    z = z.parent.parent;
                }
                
                else {
                    if (z == z.parent.right) {
                        z = z.parent;
                        leftRotate(z);
                    }
                    
                    z.parent.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    rightRotate(z.parent.parent);
                }
            }
            else {
                Node uncle = z.parent.parent.left; 
                
                if (uncle != null && uncle.color == Color.RED) {
                    z.parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    z = z.parent.parent;
                }
                
                else {
                    if (z == z.parent.left) {
                        z = z.parent;
                        rightRotate(z);
                    }
                    
                    z.parent.color = Color.BLACK;
                    z.parent.parent.color = Color.RED;
                    leftRotate(z.parent.parent);
                }
            }
        }
        this.root.color = Color.BLACK; 
    }



    public void inOrder() {
        inOrder(this.root);
    }

    private void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.data + "(" + (node.color == Color.RED ? "R" : "B") + ") ");
            inOrder(node.right);
        }
    }
}
