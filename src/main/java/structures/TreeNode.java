package structures;
/**
 * Clase que representa un nodo en un árbol binario
 * @author Jaime Landázuri
 */
public class TreeNode {
    int value; // tipo de dato del dataset
    TreeNode left;
    TreeNode right;

    public TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}
