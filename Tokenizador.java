/**
 * Clase Tokenizador - Separa una expresion en tokens.
 * @author María Fernanda Cantillo
 */
public class Tokenizador {
    
    //Atributos.
    private String expresion;
    private String[] tokens;
    private int cantidadTokens;
    private int capacidadMaxima;
    
    //Constructor.
    public Tokenizador() {
        this.capacidadMaxima = 100;
        this.tokens = new String[capacidadMaxima];
        this.cantidadTokens = 0;
        this.expresion = "";
    }
    
    //Getters.
    public String getExpresion() {
        return expresion;
    }
    
    public String[] getTokens() {
        return tokens;
    }
    
    public int getCantidadTokens() {
        return cantidadTokens;
    }
    
    //Setters.
    public void setExpresion(String expresion) {
        this.expresion = expresion;
    }
    
    //Métodos.
    private boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }
    
    private boolean esLetra(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }
    
    private boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
    
    private boolean esParentesis(char c) {
        return c == '(' || c == ')';
    }
    
    private boolean esEspacioBlanco(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r';
    }
    
    public boolean tokenizar(String expresion) {
        this.expresion = expresion;
        this.cantidadTokens = 0;
        
        for (int i = 0; i < capacidadMaxima; i++) {
            tokens[i] = null;
        }
        
        if (expresion == null || expresion.trim().isEmpty()) {
            System.out.println("Error: La expresion esta vacia.");
            return false;
        }
        
        int i = 0;
        int longitud = expresion.length();
        
        while (i < longitud) {
            char caracterActual = expresion.charAt(i);
            
            if (esEspacioBlanco(caracterActual)) {
                i++;
                continue;
            }
            
            // Procesar numeros
            if (esDigito(caracterActual)) {
                StringBuilder numero = new StringBuilder();
                boolean tienePuntoDecimal = false;
                
                while (i < longitud && (esDigito(expresion.charAt(i)) || expresion.charAt(i) == '.')) {
                    if (expresion.charAt(i) == '.') {
                        if (tienePuntoDecimal) {
                            System.out.println("Error: Numero con multiples puntos decimales.");
                            return false;
                        }
                        tienePuntoDecimal = true;
                    }
                    numero.append(expresion.charAt(i));
                    i++;
                }
                
                if (cantidadTokens >= capacidadMaxima) {
                    System.out.println("Error: Se excedio la cantidad maxima de tokens.");
                    return false;
                }
                tokens[cantidadTokens] = numero.toString();
                cantidadTokens++;
                continue;
            }
            
            // Procesar variables
            if (esLetra(caracterActual)) {
                StringBuilder variable = new StringBuilder();
                
                while (i < longitud && (esLetra(expresion.charAt(i)) || esDigito(expresion.charAt(i)))) {
                    variable.append(expresion.charAt(i));
                    i++;
                }
                
                if (cantidadTokens >= capacidadMaxima) {
                    System.out.println("Error: Se excedio la cantidad maxima de tokens.");
                    return false;
                }
                tokens[cantidadTokens] = variable.toString();
                cantidadTokens++;
                continue;
            }
            
            // Procesar operadores
            if (esOperador(caracterActual)) {
                if (cantidadTokens >= capacidadMaxima) {
                    System.out.println("Error: Se excedio la cantidad maxima de tokens.");
                    return false;
                }
                tokens[cantidadTokens] = String.valueOf(caracterActual);
                cantidadTokens++;
                i++;
                continue;
            }
            
            // Procesar parentesis
            if (esParentesis(caracterActual)) {
                if (cantidadTokens >= capacidadMaxima) {
                    System.out.println("Error: Se excedio la cantidad maxima de tokens.");
                    return false;
                }
                tokens[cantidadTokens] = String.valueOf(caracterActual);
                cantidadTokens++;
                i++;
                continue;
            }
            
            System.out.println("Error: Caracter no valido encontrado: '" + caracterActual + "'");
            return false;
        }
        
        return true;
    }
    
    public String obtenerToken(int indice) {
        if (indice < 0 || indice >= cantidadTokens) {
            return null;
        }
        return tokens[indice];
    }
    
    public boolean esOperando(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        char primerCaracter = token.charAt(0);
        return esDigito(primerCaracter) || esLetra(primerCaracter);
    }
    
    public boolean esOperadorToken(String token) {
        if (token == null || token.length() != 1) {
            return false;
        }
        return esOperador(token.charAt(0));
    }
    
    public boolean esParentesisApertura(String token) {
        return token != null && token.equals("(");
    }
    
    public boolean esParentesisCierre(String token) {
        return token != null && token.equals(")");
    }
    
    public void imprimirTokens() {
        System.out.println("Tokens encontrados (" + cantidadTokens + "):");
        for (int i = 0; i < cantidadTokens; i++) {
            String tipo;
            if (esOperando(tokens[i])) {
                tipo = "Operando";
            } else if (esOperadorToken(tokens[i])) {
                tipo = "Operador";
            } else if (esParentesisApertura(tokens[i])) {
                tipo = "Parentesis apertura";
            } else if (esParentesisCierre(tokens[i])) {
                tipo = "Parentesis cierre";
            } else {
                tipo = "Desconocido";
            }
            System.out.println("  [" + i + "] " + tokens[i] + " (" + tipo + ")");
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Expresion: ").append(expresion).append("\n");
        sb.append("Tokens: ");
        for (int i = 0; i < cantidadTokens; i++) {
            sb.append(tokens[i]);
            if (i < cantidadTokens - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
