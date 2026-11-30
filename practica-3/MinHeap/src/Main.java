import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);

    private static final MinHeap monticulo = new MinHeap();

    public static void main(String[] args) {
        menu();
        entrada.close();
    }

    public static void menu(){
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();
            switch (opcion){
                case 1 -> opcionInsertar();
                case 2 -> opcionPop();
                case 3 -> opcionPeek();
                case 4 -> opcionHeapify();
                case 5 -> imprimirEstado();
                case 0 -> System.out.println("Saliendo del programa. ¡Hasta luego!");
                default -> System.out.println("Opción inválida. Intente de nuevo.\n");
            }

        } while (opcion != 0);
    }

    private static void mostrarOpciones(){
        System.out.println("========== MONTÍCULO MÍNIMO (MIN-HEAP) ==========");
        System.out.println("1. Insertar un valor");
        System.out.println("2. Eliminar el mínimo (pop)");
        System.out.println("3. Consultar el mínimo (peek)");
        System.out.println("4. Construir el montículo a partir de un arreglo (heapify)");
        System.out.println("5. Mostrar el montículo");
        System.out.println("0. Salir");
        System.out.println("=================================================");
    }

    private static void opcionInsertar(){
        int valor = leerEntero("Ingrese el valor a insertar (entero no negativo): ");
        monticulo.insertar(valor);

        if (valor >= 0){
            System.out.println("Valor " + valor + " insertado correctamente.");
            imprimirEstado();
        }
    }

    private static void opcionPop(){
        int minimo = monticulo.pop();

        if (minimo != -1){
            System.out.println("Se eliminó el mínimo: " + minimo);
            imprimirEstado();
        }
    }

    private static void opcionPeek(){
        int minimo = monticulo.peek();

        if (minimo != -1){
            System.out.println("El mínimo actual es: " + minimo + "\n");
        }
    }

    private static void opcionHeapify(){
        System.out.println("Atención: esta opción reemplaza el contenido actual del montículo.");
        System.out.print("Ingrese los valores separados por espacios o comas (ej. 9 4 7 1 8): ");
        String linea = entrada.nextLine().trim();

        if (linea.isEmpty()){
            System.out.println("No se ingresaron valores. El montículo no fue modificado.\n");
            return;
        }

        String[] partes = linea.split("[,\\s]+");
        int[] arreglo = new int[partes.length];
        try {
            for (int i = 0; i < partes.length; i++){
                arreglo[i] = Integer.parseInt(partes[i]);
            }
        } catch (NumberFormatException e){
            System.out.println("Entrada inválida: todos los valores deben ser números enteros. El montículo no fue modificado.\n");
            return;
        }

        monticulo.heapify(arreglo);
        imprimirEstado();
    }

    private static void imprimirEstado(){
        System.out.println("Montículo actual: " + monticulo);
        System.out.println("Por niveles:");
        System.out.println(monticulo.mostrarPorNiveles());
    }

    private static int leerEntero(String mensaje){
        while (true){
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e){
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
            }
        }
    }
}
