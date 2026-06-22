/**
 * Clase Pila - Implementacion estatica con arreglo de nodos.
 * @author María Fernanda Cantillo
 */
public class Pila {
    
    //Atributos.
    private Nodo[] elementos;
    private int top;
    private int capacidad;
    
    //Constructor.
    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new Nodo[capacidad];
        this.top = -1;
    }
    
    public Pila() {
        this.capacidad = 100;
        this.elementos = new Nodo[capacidad];
        this.top = -1;
    }
    
    //Getters.
    public Nodo[] getElementos() {
        return elementos;
    }
    
    public int getTop() {
        return top;
    }
    
    public int getCapacidad() {
        return capacidad;
    }
    
    //Setters.
    public void setElementos(Nodo[] elementos) {
        this.elementos = elementos;
    }
    
    public void setTop(int top) {
        this.top = top;
    }
    
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    //Métodos.
    public boolean estaVacia() {
        return top == -1;
    }
    
    public boolean estaLlena() {
        return top == capacidad - 1;
    }
    
    public boolean push(char caracter) {
        if (estaLlena()) {
            System.out.println("No se puede ingresar otro caracter porque la pila esta llena.");
            return false;
        }
        top++;
        elementos[top] = new Nodo(caracter);
        return true;
    }
    
    public char pop() {
        if (estaVacia()) {
            System.out.println("La pila se encuentra vacia. No se puede extraer ningun elemento.");
            return '\0';
        }
        char caracter = elementos[top].getCaracter();
        elementos[top] = null;
        top--;
        return caracter;
    }
    
    public char peek() {
        if (estaVacia()) {
            System.out.println("La pila se encuentra vacia. No hay elemento en la cima.");
            return '\0';
        }
        return elementos[top].getCaracter();
    }
    
    public int tamanio() {
        return top + 1;
    }
    
    public void vaciar() {
        while (!estaVacia()) {
            pop();
        }
    }
    
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Pila vacia";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Pila (cima -> base): ");
        for (int i = top; i >= 0; i--) {
            sb.append(elementos[i].getCaracter());
            if (i > 0) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }
}
