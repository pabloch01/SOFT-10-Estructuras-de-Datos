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

    //Intercambia los valores de dos casillas del monticulo
    private void intercambiar(int i, int j){
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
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
        //Caso base: la cima (i = 0) no tiene padre, el nodo ya no puede subir mas.
        //Nota: en Java (0 - 1)/2 da 0 y no -1, porque la division entera trunca hacia cero;
        //por eso la condicion de parada se evalua sobre i y no sobre el indice del padre.
        if (i <= 0){
            return;
        }
        int padre = getPadre(i);
        //Si el nodo es menor que su padre, se intercambian y se repite el proceso desde la nueva posicion del nodo
        if (monticulo.get(i) < monticulo.get(padre)){
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    public int pop(){
        if (estaVacio()){
            System.out.println("El monticulo está vacio.\n");
            return -1;
        }
        int temp = monticulo.getFirst();
        //Si la cima es el unico elemento, basta con retirarlo
        if (monticulo.size() == 1){
            monticulo.removeLast();
            return temp;
        }
        //Se retira el elemento de la ultima casilla y se coloca en la cima (sobrescribiendo el minimo)
        monticulo.set(0, monticulo.removeLast());
        //Invocar downHeapify() sobre la cima tras enviar al inicio del array el elemento de la ultima casilla
        downHeapify(0);
        return temp;
    }

    private void downHeapify(int i){
        int izq = getIzq(i);
        int der = getDer(i);
        int menor = i;

        //Se busca el menor entre el nodo y sus hijos existentes
        if (izq < monticulo.size() && monticulo.get(izq) < monticulo.get(menor)){
            menor = izq;
        }
        if (der < monticulo.size() && monticulo.get(der) < monticulo.get(menor)){
            menor = der;
        }

        //Caso base: el nodo ya es menor o igual que sus hijos (o es una hoja)
        //Si no, se intercambia con su hijo mas pequeño y se repite el proceso desde esa posicion
        if (menor != i){
            intercambiar(i, menor);
            downHeapify(menor);
        }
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
