import java.util.ArrayList;

public class MinHeap {

    //Atributos
    private ArrayList<Integer> monticulo;

    //Métodos
    //Constructor
    public MinHeap(){
        monticulo = new ArrayList<>();
    }

    //Operaciones
    private boolean estaVacio(){
        return monticulo.isEmpty();
    }

    private int getPadre(int i){
        return (i - 1)/2;
    }

    private int getIzq(int i){
        return (2 * i) + 1;
    }

    private int getDer(int i){
        return (2 * i) + 2;
    }

    public void insertar(int nodo){
        if (nodo < 0){
            System.out.println("El monticulo no puede almacenar datos negativos.\n");
            return;
        }
        monticulo.add(nodo);
        //Invocar upHeapify() sobre la casilla del nodo recien ingresado (length - 1)
        upHeapify(monticulo.size() - 1);
        
    }

    private void upHeapify(int i){
        int padre = monticulo.get(getPadre(i));
        int valorNodo = monticulo.get(i);
        int temp;
        while (padre > valorNodo){
            temp = padre;
            padre = monticulo.set(getPadre(i), i);
            valorNodo = temp;
        }
    }

    public int pop(){
        if (estaVacio()){
            System.out.println("El monticulo está vacio.\n");
            return -1;
        }
        int temp = monticulo.removeFirst();
        monticulo.set(0, );
        //Invocar downHeapify() sobre la cima tras enviar al inicio del array el elemento de la ultima casilla
        return temp;
    }

    private void downHeapify(int i){

    }

    public int peek(){
        if (estaVacio()){
            System.out.println("El monticulo no puede almacenar datos negativos.\n");
            return -1;
        }
        return monticulo.getFirst();
    }

    public void heapify(int[] arreglo){
        //Verificar que el parametro arreglo no contenga numeros negativos (for loop, recorre el arreglo de inicio a fin y retorna true solo si no encontro ningun negativo)
        //Vaciar lo que actualmente haya en el atributo monticulo
        //Ordenar el arreglo recibido para que cumpla con el principio de ordenamiento
        //Copiar los contenidos del arreglo ya ordenado en el atributo monticulo

        //Se toma el ultimo nodo padre, y aplicarle downHeapify desde esa casilla hasta 0
    }
}
