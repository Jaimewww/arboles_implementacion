package structures;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Clase que representa un árbol binario y sus recorridos
 * Recorridos implementados:
 * - Preorden
 * - Inorden
 * - Postorden
 * - Por niveles (BFS)
 * @author Jaime Landázuri
 */


public class BinaryTree {
    TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    // recorrido preorden: raíz, izquierda, derecha
    public List<Integer> preOrder(TreeNode node) {
        List<Integer> resultado = new ArrayList<>();
        preOrderHelper(node, resultado);
        return resultado;
    }

    private void preOrderHelper(TreeNode node, List<Integer> lista) {
        if (node == null) return;
        lista.add(node.value); // raíz
        preOrderHelper(node.left, lista); // izquierda
        preOrderHelper(node.right, lista);// derecha
    }

    // recorrido inorden: izquierda, raíz, derecha
    public List<Integer> inOrder(TreeNode node) {
        List<Integer> resultado = new ArrayList<>();
        inOrderHelper(node, resultado);
        return resultado;
    }

    private void inOrderHelper(TreeNode node, List<Integer> lista) {
        if (node == null) return;
        inOrderHelper(node.left, lista);  // izquierda
        lista.add(node.value); // raíz
        inOrderHelper(node.right, lista); // derecha
    }

    // recorrido inorden: izquierda, raíz, derecha
    public List<Integer> postOrder(TreeNode node) {
        List<Integer> resultado = new ArrayList<>();
        postOrderHelper(node, resultado);
        return resultado;
    }

    private void postOrderHelper(TreeNode node, List<Integer> lista) {
        if (node == null) return;
        postOrderHelper(node.left, lista); // izquierda
        postOrderHelper(node.right, lista);// derecha
        lista.add(node.value); // raiz
    }

    // recorrido por niveles (BFS)
    public List<Integer> levelOrder(TreeNode node) {
        List<Integer> resultado = new ArrayList<>();
        if (node == null) return resultado;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            resultado.add(current.value); // Agregamos a la lista en vez de imprimir

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return resultado;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    public TreeNode getRoot() {
        return this.root;
    }
}