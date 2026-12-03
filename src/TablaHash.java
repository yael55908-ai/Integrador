public class TablaHash {
    // Tamano primo mayor a 10,000 para que quepan todos con espacio libre.
    // En la defensa en clase, cambialo a 10007 para observar como suben las colisiones.
    private final int TAM = 15013;
    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    public int funcionHash(int codigo) {
        // TODO 1: Calcula y retorna el indice usando Math.abs(codigo) % TAM
        return Math.abs(codigo) % TAM;
    }

    public void insertar(Producto p) {
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        // TODO 2: Exploracion Lineal
        int indice = funcionHash(p.getCodigo());

        // Mientras la casilla este ocupada: contamos la colision y avanzamos (circular)
        while (tabla[indice] != null) {
            totalColisiones++;
            indice = (indice + 1) % TAM;
        }

        tabla[indice] = p;   // primer espacio vacio encontrado
        totalElementos++;
    }

    public Producto buscar(int codigo) {
        // TODO 3: Busqueda con Exploracion Lineal
        int indice = funcionHash(codigo);
        int intentos = 0;

        // intentos < TAM evita un ciclo infinito si la tabla se llenara por completo
        while (tabla[indice] != null && intentos < TAM) {
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            indice = (indice + 1) % TAM;
            intentos++;
        }

        return null; // topamos con un hueco (o dimos la vuelta completa): no existe
    }

    public int getTam() {
        return TAM;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }
}