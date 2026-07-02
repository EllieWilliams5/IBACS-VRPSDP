package vrpsdp.modelado;

/**
 * Clase para representar un vértice en las gráficas ejemplares.
 *
 * Los vértices van a representar a los clientes y al depósito.
 *
 * Todos los vértices tienen 5 atributos: Un identificador, demanda de
 * entrega, demanda de recolección y un par de coordenadas (x,y).
 *
 * El identificador y las demandas deben ser no negativos; las coordenadas
 * deben ser reales finitos.
 *
 * Para el vértice que represente al depósito, los primeros tres atributos
 * deben ser iguales a 0.
 */
public class Vertice {

    
    // Atributos.

    
    /* Identificador del vértice. */
    private final int id;
    /* Coordenada horizontal (eje x) del vértice en el plano. */
    private final double x;
    /* Coordenada vertical (eje y) del vértice en el plano. */
    private final double y;
    /* Demanda de entrega del vértice. */
    private int entrega;
    /* Demanda de recolección del vértice. */
    private int recoleccion;


    // Constructor.

    
    /**
     * Creación de un vértice mediante los parámetros de entrada. Los atributos
     * tienen condiciones para ser aceptados.
     * @param id: el identificador del vértice.
     * @param x: coordenada x del vértice.
     * @param y: coordenada y del vértice.
     * @param entrega: la demanda de entrega del vértice.
     * @param recoleccion: la demanda de recolección del vértice.
     * @throws IllegalArgumentException si el id o las demandas son valores
     *         negativos, si alguna coordenada no es finita, o si el depósito
     *         (id 0) tiene demandas distintas de 0.
     */
    public Vertice(int id, double x, double y, int entrega, int recoleccion) {

	// Estas condicionales son verificadas en la clase LecturaEjemplar.java,
	// así que en teoría, nunca debería arrojarse una excepción en esta parte.
	// Aun asi, nunca esta demás poner una barrera. Resulta útil para cuando
	// se hagan las pruebas unitarias.

        // El identificador y las demandas deben ser no negativos.
        if (id < 0)
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        if (entrega < 0)
            throw new IllegalArgumentException("La demanda de entrega no puede ser negativa.");
        if (recoleccion < 0)
            throw new IllegalArgumentException("La demanda de recolección no puede ser negativa.");

        // Las coordenadas deben ser números finitos.
        if (Double.isNaN(x) || Double.isInfinite(x) || Double.isNaN(y) || Double.isInfinite(y))
            throw new IllegalArgumentException("Las coordenadas deben ser números finitos.");

        // El depósito (id 0) debe tener demandas iguales a 0.
        if (id == 0 && (entrega != 0 || recoleccion != 0))
            throw new IllegalArgumentException("El depósito (id 0) debe tener entrega y recolección iguales a 0.");

	// Si se pasaron todas las barreras, creamos el vértice.
        this.id = id;
        this.x = x;
        this.y = y;
        this.entrega = entrega;
        this.recoleccion = recoleccion;
	
    }


    // Getters de un Vértice. No considero necesario agregar Setters.


    /**
     * Regresa el identificador del vértice.
     * @return identificador del vértice.
     */
    public int getId() {
        return id;
    }

    
    /**
     * Regresa la coordenada x del vértice.
     * @return la coordenada x del vértice.
     */
    public double getX() {
        return x;
    }

    
    /**
     * Regresa la coordenada y del vértice.
     * @return la coordenada y del vértice.
     */
    public double getY() {
        return y;
    }
    
    
    /**
     * Regresa la demanda de entrega del vértice.
     * @return demanda de entrega del vértice.
     */
    public int getEntrega() {
        return entrega;
    }

    
    /**
     * Regresa la demanda de recolección del vértice.
     * @return demanda de recolección del vértice.
     */
    public int getRecoleccion() {
        return recoleccion;
    }



    // Métodos de un Vértice.


    
    /**
     * Regresa si el vértice es del depósito.
     * @return <code>true</code> si el vértice se trata del depósito.
     *         Para saber esto, verificamos si su identificador es 0.
     *         <code>false</code> en otro caso.
     */
    public boolean esDeposito() {
        return id == 0;
    }


    
    /**
     * Calcula la distancia euclidiana entre este vértice y un vértice vecino.
     * Esta distancia se usará como peso de las aristas en los ejemplares.
     * La distancia euclidiana esta definida como:
     * raizCuadrada( (x_2 - x_1)² + (y_2 - y_1)² )
     * @param vecino: El vértice vecino del que se quiere saber su distancia.
     * @return la distancia euclidiana entre este vértice y el recibido.
     */
    public double distancia(Vertice vecino) {

	// (x_2 - x_1)² 
        double diferenciaX = Math.pow(vecino.x - this.x, 2);
	
	// (y_2 - y_1)²
        double diferenciaY = Math.pow(vecino.y - this.y, 2);

	// raizCuadrada( (x_2 - x_1)² + (y_2 - y_1)² )
        return Math.sqrt(diferenciaX + diferenciaY);
	
    }

    
    
    /**
     * Regresa la representación en cadena del vértice.
     * @return una representación en cadena del vértice.
     */
    public String toString() {

        // Si se trata del depósito, imprimimos un mensaje único.
        if(this.esDeposito())
            return "\n - Depósito 0 : Demanda y recolección nulos.";

        // En otro caso, imprimimos los datos del cliente.
        String vertice = String.format("\n - Cliente %s : Coordenadas = (%f,%f) | Entrega = %d | Recolección = %d",
                                       this.getId(), this.getX(), this.getY(), this.getEntrega(), this.getRecoleccion());

        return vertice;
	
    }


    
    // Pequeña demostración de la clase.

    
    
    /**
     * Método main. Se crean unos cuantos vértices, los imprime y calcula una distancia.
     */
    public static void main(String[] args) {

        System.out.println("\n >>>> Demostración de la clase Vertice <<<< ");

	// Se crean 3 vértices.
	System.out.println("\n *** 1 - Creación de 3 vértices ***");
	
        Vertice deposito = new Vertice(0, 50.0, 50.0, 0, 0);
        Vertice cliente1 = new Vertice(1, 0.0, 0.0, 5, 3);
        Vertice cliente2 = new Vertice(2, 3.0, 4.0, 4, 2);

	System.out.println("\n - Creación exitosa :)");
		
	// Se imprimen sus valores.
	System.out.println("\n *** 2 - toString() de esos 3 vértices ***");
	
        System.out.println(deposito.toString());
        System.out.println(cliente1.toString());
        System.out.println(cliente2.toString());

	// Prueba para esDeposito().
	System.out.println("\n *** 3 - ejecución de esDeposito() ***");			
        System.out.printf("%n - ¿El vértice 0 es depósito? %b%n", deposito.esDeposito());
        System.out.printf("%n - ¿El vértice 1 es depósito? %b%n", cliente1.esDeposito());
	
        // El cliente 1 está en (0,0) y el cliente 2 en (3,4). La distancia debe ser 5.
	System.out.println("\n *** 4 - Calculo de distancia entre dos vértices ***");				
        System.out.println("\n - La distancia entre el cliente 1 y el cliente 2 es = " + 
			   cliente1.distancia(cliente2));
	
	System.out.println("\n >>>> Fin <<<<\n");
    }
    
    
    // Fin de la clase Vértice.
    
} 
