package structures;

/**
 * Clase que representa un nodo en un árbol binario
 * @author Jaime Landázuri
 */
public class TreeNode {
    public int value;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}