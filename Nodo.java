/**
 * Clase Nodo - Representa un caracter para la pila.
 * @author María Fernanda Cantillo
 */
public class Nodo {
    
    //Atributos.
    private char caracter;
    
    //Constructor.
    public Nodo(char caracter) {
        this.caracter = caracter;
    }
    
    public Nodo() {
        this.caracter = ' ';
    }
    
    //Getters.
    public char getCaracter() {
        return caracter;
    }
    
    //Setters.
    public void setCaracter(char caracter) {
        this.caracter = caracter;
    }
    
    //Métodos.
    @Override
    public String toString() {
        return String.valueOf(caracter);
    }
}
