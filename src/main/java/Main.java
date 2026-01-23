import io.LectorMatriz;
import io.SelectorDeArchivo;
import io.ValidadorMatriz;
import structures.BinaryTree;
import structures.TreeNode;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static BinaryTree currentTree = null;
    private static int nodosCount = 0;
    private static final Scanner scanner = new Scanner(System.in);


    public static class ANSI {
        public static final String RESET = "\u001B[0m";
        public static final String GREEN = "\u001B[32m";
        public static final String GREEN_BOLD = "\u001B[1;32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String YELLOW_BOLD = "\u001B[1;33m";
        public static final String BLUE = "\u001B[34m";
        public static final String BLUE_BOLD = "\u001B[1;34m";
        public static final String CYAN = "\u001B[36m";
        public static final String MAGENTA = "\u001B[35m";
        public static final String MAGENTA_BOLD = "\u001B[1;35m";
        public static final String WHITE_BOLD = "\u001B[1;37m";
    }

    public static void main(String[] args) {
        boolean running = true;

        Path rutaDatasets = Paths.get(".");

        while (running) {
            printMenu();
            int option = getIntInput(ANSI.YELLOW_BOLD + ">> Seleccione una opción: " + ANSI.RESET);

            switch (option) {
                case 1:
                    cargarArbolInteractivo(rutaDatasets);
                    break;
                case 2:
                    ejecutarRecorrido("PREORDEN");
                    break;
                case 3:
                    ejecutarRecorrido("INORDEN");
                    break;
                case 4:
                    ejecutarRecorrido("POSTORDEN");
                    break;
                case 5:
                    ejecutarRecorrido("NIVELES");
                    break;
                case 6:
                    mostrarInformacionArbol();
                    break;
                case 7:
                    System.out.println(ANSI.BLUE_BOLD + "\nSaliendooooo" + ANSI.RESET);
                    running = false;
                    break;
                default:
                    System.out.println(ANSI.MAGENTA_BOLD + "Opción no valida. Por favor elija entre 1 y 7." + ANSI.RESET);
            }

            if (running) {
                System.out.println(ANSI.BLUE + "\n[Presione Enter para volver al menú principal...]" + ANSI.RESET);
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n" + ANSI.BLUE_BOLD + "============================================================" + ANSI.RESET);
        System.out.println(ANSI.BLUE_BOLD + "                       TALLER 9 ÁRBOLES" + ANSI.RESET);
        System.out.println(ANSI.BLUE_BOLD + "============================================================" + ANSI.RESET);

        if (currentTree != null) {
            System.out.println(" " + ANSI.GREEN_BOLD + "ESTADO: Árbol cargado en memoria." + ANSI.RESET);
            System.out.println("    " + ANSI.GREEN + "Nodos:   " + nodosCount + ANSI.RESET);
            System.out.println("    " + ANSI.GREEN + "Raíz ID: " + currentTree.getRoot().value + ANSI.RESET);
        } else {
            System.out.println(" " + ANSI.YELLOW_BOLD + "ESTADO: No hay ningún árbol cargado." + ANSI.RESET);
        }

        System.out.println(ANSI.BLUE_BOLD + "------------------------------------------------------------" + ANSI.RESET);
        System.out.println(ANSI.WHITE_BOLD + " 1. " + ANSI.RESET + "CARGAR ÁRBOL (DATASET)");
        System.out.println(ANSI.WHITE_BOLD + " 2. " + ANSI.RESET + "RECORRIDO PREORDEN " + ANSI.CYAN + "(Raíz - Izq - Der)" + ANSI.RESET);
        System.out.println(ANSI.WHITE_BOLD + " 3. " + ANSI.RESET + "RECORRIDO INORDEN  " + ANSI.CYAN + "(Izq - Raíz - Der)" + ANSI.RESET);
        System.out.println(ANSI.WHITE_BOLD + " 4. " + ANSI.RESET + "RECORRIDO POSTORDEN " + ANSI.CYAN + "(Izq - Der - Raíz)" + ANSI.RESET);
        System.out.println(ANSI.WHITE_BOLD + " 5. " + ANSI.RESET + "RECORRIDO POR NIVELES " + ANSI.CYAN + "(BFS)" + ANSI.RESET);
        System.out.println(ANSI.WHITE_BOLD + " 6. " + ANSI.RESET + "VER DETALLES DEL ÁRBOL");
        System.out.println(ANSI.WHITE_BOLD + " 7. " + ANSI.RESET + "SALIR");
        System.out.println(ANSI.BLUE_BOLD + "============================================================" + ANSI.RESET);
    }

    private static void cargarArbolInteractivo(Path carpeta) {
        try {
            System.out.println("\n" + ANSI.BLUE + "--- CARGAR NUEVO DATASET ---" + ANSI.RESET);

            SelectorDeArchivo selector = new SelectorDeArchivo();
            Path archivoSeleccionado = selector.escogerArchivoDeCarpeta(carpeta);

            System.out.println("\nLeyendo archivo: " + ANSI.YELLOW + archivoSeleccionado.getFileName() + ANSI.RESET + "...");

            int[][] matriz = LectorMatriz.cargar(archivoSeleccionado.toString());

            System.out.print("Validando estructura de datos... ");
            ValidadorMatriz.validar(matriz);
            System.out.println(ANSI.GREEN_BOLD + "OK." + ANSI.RESET);

            System.out.print("Construyendo nodos y enlaces... ");
            currentTree = construirArbolDesdeMatriz(matriz);
            nodosCount = matriz.length;
            System.out.println(ANSI.GREEN_BOLD + "OK." + ANSI.RESET);

            System.out.println("\n" + ANSI.GREEN_BOLD + "Árbol cargado exitosamente" + ANSI.RESET);

        } catch (IOException e) {
            System.err.println(ANSI.MAGENTA_BOLD + "\nError de lectura: " + e.getMessage() + ANSI.RESET);
        } catch (IllegalArgumentException e) {
            System.err.println(ANSI.MAGENTA_BOLD + "\nDatos inválidos: " + e.getMessage() + ANSI.RESET);
        } catch (Exception e) {
            System.err.println(ANSI.MAGENTA_BOLD + "\nError inesperado: " + e.getMessage() + ANSI.RESET);
        }
    }

    private static void ejecutarRecorrido(String tipo) {
        if (currentTree == null) {
            System.out.println(ANSI.MAGENTA_BOLD + "\nError: Primero debe cargar un árbol (Opción 1)." + ANSI.RESET);
            return;
        }

        List<Integer> resultado = null;
        TreeNode raiz = currentTree.getRoot();

        switch (tipo) {
            case "PREORDEN":
                resultado = currentTree.preOrder(raiz);
                break;
            case "INORDEN":
                resultado = currentTree.inOrder(raiz);
                break;
            case "POSTORDEN":
                resultado = currentTree.postOrder(raiz);
                break;
            case "NIVELES":
                resultado = currentTree.levelOrder(raiz);
                break;
        }

        if (resultado != null) {
            System.out.println(ANSI.YELLOW_BOLD + "Resultado: " + ANSI.RESET + resultado);
            System.out.println(ANSI.CYAN + "Total elementos visitados: " + resultado.size() + ANSI.RESET);
        }
    }

    private static void mostrarInformacionArbol() {
        if (currentTree == null) {
            System.out.println(ANSI.MAGENTA_BOLD + "\nNo hay árbol cargado." + ANSI.RESET);
            return;
        }
        System.out.println("\n" + ANSI.BLUE_BOLD + "--- Información del Árbol ---" + ANSI.RESET);
        System.out.println("Raíz del árbol: " + ANSI.GREEN + currentTree.getRoot().value + ANSI.RESET);
        System.out.println("Total de nodos: " + ANSI.GREEN + nodosCount + ANSI.RESET);
    }

    private static BinaryTree construirArbolDesdeMatriz(int[][] matriz) {
        int cantidadNodos = matriz.length;
        TreeNode[] nodos = new TreeNode[cantidadNodos];

        for (int i = 0; i < cantidadNodos; i++) {
            nodos[i] = new TreeNode(matriz[i][1]);
        }

        for (int i = 0; i < cantidadNodos; i++) {
            int idIzq = matriz[i][2];
            int idDer = matriz[i][3];

            if (idIzq != -1) nodos[i].left = nodos[idIzq];
            if (idDer != -1) nodos[i].right = nodos[idDer];
        }

        BinaryTree arbol = new BinaryTree();
        arbol.setRoot(nodos[0]);
        return arbol;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println(ANSI.MAGENTA + "Entrada inválida. Por favor ingrese un número entero." + ANSI.RESET);
            scanner.next();
            System.out.print(prompt);
        }
        int res = scanner.nextInt();
        scanner.nextLine();
        return res;
    }
}