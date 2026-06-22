import java.util.Scanner;

/**
 * Clase Main - Analizador de expresiones aritmeticas.
 * @author María Fernanda Cantillo
 */
public class Main {
    
    //Atributos.
    private Pila pila;
    private Tokenizador tokenizador;
    private String expresionActual;
    private Scanner scanner;
    
    //Constructor.
    public Main() {
        this.pila = new Pila(100);
        this.tokenizador = new Tokenizador();
        this.expresionActual = "";
        this.scanner = new Scanner(System.in);
    }
    
    //Métodos.
    private void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("  ANALIZADOR DE EXPRESIONES ARITMETICAS");
        System.out.println("========================================");
        System.out.println("1. Ingresar nueva expresion aritmetica");
        System.out.println("2. Validar expresion ingresada");
        System.out.println("3. Mostrar tokens de la expresion");
        System.out.println("4. Salir del programa");
        System.out.println("----------------------------------------");
        if (!expresionActual.isEmpty()) {
            System.out.println("Expresion actual: " + expresionActual);
            System.out.println("----------------------------------------");
        }
        System.out.print("Seleccione una opcion: ");
    }
    
    private int leerOpcion() {
        String entrada = scanner.nextLine().trim();
        
        if (entrada.isEmpty()) {
            return -1;
        }
        
        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);
            if (c < '0' || c > '9') {
                return -1;
            }
        }
        
        int opcion = 0;
        for (int i = 0; i < entrada.length(); i++) {
            opcion = opcion * 10 + (entrada.charAt(i) - '0');
        }
        
        return opcion;
    }
    
    private void ingresarExpresion() {
        System.out.println("\n--- INGRESAR EXPRESION ---");
        System.out.println("Ingrese una expresion aritmetica.");
        System.out.println("Puede contener: numeros, variables, operadores (+, -, *, /) y parentesis.");
        System.out.print("Expresion: ");
        
        expresionActual = scanner.nextLine();
        
        if (expresionActual.trim().isEmpty()) {
            System.out.println("Advertencia: Se ingreso una expresion vacia.");
        } else {
            System.out.println("Expresion guardada correctamente: " + expresionActual);
        }
        System.out.println();
        System.out.print("Presione Enter para continuar...");
        scanner.nextLine();
    }
    
    private void validarExpresion() {
        System.out.println("\n--- VALIDACION DE EXPRESION ---");
        
        if (expresionActual == null || expresionActual.trim().isEmpty()) {
            System.out.println("Error: No hay ninguna expresion ingresada.");
            System.out.println("Por favor, primero ingrese una expresion (opcion 1).");
            System.out.println();
            System.out.print("Presione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.println("Expresion a validar: " + expresionActual);
        System.out.println();
        
        System.out.println("Paso 1: Tokenizando la expresion...");
        if (!tokenizador.tokenizar(expresionActual)) {
            System.out.println("RESULTADO: Expresion INVALIDA");
            System.out.println("Razon: Error durante la tokenizacion.");
            System.out.println();
            System.out.print("Presione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        int cantidadTokens = tokenizador.getCantidadTokens();
        System.out.println("Se encontraron " + cantidadTokens + " tokens.");
        
        if (cantidadTokens == 0) {
            System.out.println("RESULTADO: Expresion INVALIDA");
            System.out.println("Razon: La expresion no contiene elementos validos.");
            System.out.println();
            System.out.print("Presione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.println("\nPaso 2: Validando estructura de la expresion...");
        String resultadoValidacion = validarEstructura();
        
        if (resultadoValidacion == null) {
            System.out.println("\nRESULTADO: Expresion VALIDA");
            System.out.println("La expresion esta correctamente formada.");
        } else {
            System.out.println("\nRESULTADO: Expresion INVALIDA");
            System.out.println("Razon: " + resultadoValidacion);
        }
        System.out.println();
        System.out.print("Presione Enter para continuar...");
        scanner.nextLine();
    }
    
    /**
     * Valida la estructura usando la pila.
     * Estados en la pila: 'O' = espera operando, 'P' = espera operador, '(' = parentesis pendiente
     */
    private String validarEstructura() {
        pila.vaciar();
        
        int cantidadTokens = tokenizador.getCantidadTokens();
        
        // Estado inicial: esperamos operando
        pila.push('O');
        
        for (int i = 0; i < cantidadTokens; i++) {
            String tokenActual = tokenizador.obtenerToken(i);
            String tokenAnterior = (i > 0) ? tokenizador.obtenerToken(i - 1) : null;
            
            // Caso: Operando
            if (tokenizador.esOperando(tokenActual)) {
                if (pila.estaVacia()) {
                    return "Operando '" + tokenActual + "' inesperado.";
                }
                
                char tope = pila.peek();
                if (tope != 'O') {
                    if (tope == 'P') {
                        return "Dos operandos consecutivos sin operador: '" + tokenAnterior + "' y '" + tokenActual + "'.";
                    }
                    return "Falta un operador antes de '" + tokenActual + "'.";
                }
                
                pila.pop();
                pila.push('P');
                continue;
            }
            
            // Caso: Operador
            if (tokenizador.esOperadorToken(tokenActual)) {
                if (pila.estaVacia()) {
                    return "Operador '" + tokenActual + "' inesperado.";
                }
                
                char tope = pila.peek();
                
                // Operador unario al inicio o despues de '('
                if (tope == 'O') {
                    boolean esSignoUnario = tokenActual.equals("-") || tokenActual.equals("+");
                    boolean alInicio = (i == 0);
                    boolean despuesDeParentesis = (tokenAnterior != null && tokenizador.esParentesisApertura(tokenAnterior));
                    
                    if (esSignoUnario && (alInicio || despuesDeParentesis)) {
                        if (i + 1 < cantidadTokens) {
                            String siguienteToken = tokenizador.obtenerToken(i + 1);
                            if (tokenizador.esOperando(siguienteToken) || tokenizador.esParentesisApertura(siguienteToken)) {
                                continue;
                            }
                        }
                        return "El operador unario '" + tokenActual + "' debe estar seguido de un operando.";
                    }
                    
                    if (tokenAnterior != null && tokenizador.esOperadorToken(tokenAnterior)) {
                        return "Dos operadores consecutivos: '" + tokenAnterior + "' y '" + tokenActual + "'.";
                    }
                    return "La expresion no puede comenzar con el operador '" + tokenActual + "'.";
                }
                
                if (tope != 'P') {
                    return "Operador '" + tokenActual + "' en posicion invalida.";
                }
                
                pila.pop();
                pila.push('O');
                continue;
            }
            
            // Caso: Parentesis de apertura
            if (tokenizador.esParentesisApertura(tokenActual)) {
                if (pila.estaVacia()) {
                    return "Parentesis de apertura inesperado.";
                }
                
                char tope = pila.peek();
                
                if (tope != 'O') {
                    return "Parentesis de apertura inesperado. Falta un operador.";
                }
                
                pila.pop();
                pila.push('(');
                pila.push('O');
                continue;
            }
            
            // Caso: Parentesis de cierre
            if (tokenizador.esParentesisCierre(tokenActual)) {
                if (pila.estaVacia()) {
                    return "Parentesis de cierre ')' sin parentesis de apertura.";
                }
                
                char tope = pila.peek();
                
                if (tope == 'O') {
                    if (tokenAnterior != null && tokenizador.esParentesisApertura(tokenAnterior)) {
                        return "Parentesis vacios '()' no permitidos.";
                    }
                    return "Expresion incompleta antes del parentesis de cierre.";
                }
                
                if (tope != 'P') {
                    return "Parentesis de cierre en posicion invalida.";
                }
                
                pila.pop();
                
                if (pila.estaVacia()) {
                    return "Parentesis de cierre ')' sin parentesis de apertura.";
                }
                
                tope = pila.peek();
                if (tope != '(') {
                    return "Parentesis de cierre ')' sin parentesis de apertura.";
                }
                
                pila.pop();
                pila.push('P');
                continue;
            }
            
            return "Token no reconocido: '" + tokenActual + "'.";
        }
        
        // Verificacion final
        if (pila.estaVacia()) {
            return "Error interno: la pila quedo vacia.";
        }
        
        char topeFinal = pila.peek();
        
        if (topeFinal == 'O') {
            String ultimoToken = tokenizador.obtenerToken(cantidadTokens - 1);
            if (tokenizador.esOperadorToken(ultimoToken)) {
                return "La expresion no puede terminar con el operador '" + ultimoToken + "'.";
            }
            return "Expresion incompleta.";
        }
        
        if (topeFinal == '(') {
            int parentesisSinCerrar = 0;
            while (!pila.estaVacia()) {
                char c = pila.pop();
                if (c == '(') {
                    parentesisSinCerrar++;
                }
            }
            return "Hay " + parentesisSinCerrar + " parentesis de apertura sin cerrar.";
        }
        
        if (topeFinal == 'P') {
            pila.pop();
            
            if (pila.estaVacia()) {
                return null; // Expresion valida
            }
            
            char restante = pila.peek();
            if (restante == '(') {
                int parentesisSinCerrar = 0;
                while (!pila.estaVacia()) {
                    char c = pila.pop();
                    if (c == '(') {
                        parentesisSinCerrar++;
                    }
                }
                return "Hay " + parentesisSinCerrar + " parentesis de apertura sin cerrar.";
            }
            
            return "Error interno.";
        }
        
        return "Error interno.";
    }
    
    private void mostrarTokens() {
        System.out.println("\n--- TOKENS DE LA EXPRESION ---");
        
        if (expresionActual == null || expresionActual.trim().isEmpty()) {
            System.out.println("No hay ninguna expresion ingresada.");
            System.out.println("Por favor, primero ingrese una expresion (opcion 1).");
            System.out.println();
            System.out.print("Presione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.println("Expresion: " + expresionActual);
        System.out.println();
        
        if (tokenizador.tokenizar(expresionActual)) {
            tokenizador.imprimirTokens();
        } else {
            System.out.println("No se pudieron obtener los tokens.");
        }
        System.out.println();
        System.out.print("Presione Enter para continuar...");
        scanner.nextLine();
    }
    
    public void ejecutar() {
        System.out.println("Bienvenido al Analizador de Expresiones Aritmeticas!");
        System.out.println("Este programa permite validar la estructura de expresiones matematicas.");
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    ingresarExpresion();
                    break;
                case 2:
                    validarExpresion();
                    break;
                case 3:
                    mostrarTokens();
                    break;
                case 4:
                    continuar = false;
                    System.out.println("\nGracias por usar el Analizador de Expresiones!");
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("\nOpcion no valida. Ingrese un numero del 1 al 4.");
                    System.out.println();
                    System.out.print("Presione Enter para continuar...");
                    scanner.nextLine();
                    break;
            }
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        Main analizador = new Main();
        analizador.ejecutar();
    }
}
