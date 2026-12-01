import java.util.Locale;

public class TablaHashEncadenada {
    private NodoHash[] tabla;
    private int capacidad;
    private int cantidadElementos;

    public TablaHashEncadenada(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new NodoHash[capacidad];
        this.cantidadElementos = 0;
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

    public void insertar(String clave, String valor) {
        int indice = calcularIndice(clave);

        // Si la clave ya existe en la cadena, solo se actualiza su valor
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                actual.valor = valor;
                return;
            }
            actual = actual.siguiente;
        }

        // Si no existe, se inserta al inicio de la cadena: O(1)
        NodoHash nuevo = new NodoHash(clave, valor);
        nuevo.siguiente = tabla[indice];
        tabla[indice] = nuevo;
        cantidadElementos++;
    }

    public String buscar(String clave) {
        int indice = calcularIndice(clave);

        // Recorrer solo la cadena de la cubeta correspondiente
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }

        // La clave no existe en la tabla
        return null;
    }

    public boolean eliminar(String clave) {
        // TODO 3: Calcular indice = calcularIndice(clave).
        // Recorrer con actual = tabla[indice] y anterior = null.
        // Al hallar actual.clave.equals(clave): si anterior == null -> tabla[indice] = actual.siguiente,
        // si no -> anterior.siguiente = actual.siguiente. Decrementar cantidadElementos y retornar true.
        // Referencia: Diapositiva 17 (Metodo eliminar reconectando nodos).
        return false;
    }

    public double calcularFactorCarga() {
        // TODO 4: Retornar (double) cantidadElementos / capacidad.
        // Referencia: Diapositiva 18 (Factor de carga lambda).
        return 0.0;
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            StringBuilder sb = new StringBuilder("Cubeta [" + i + "] -> ");
            NodoHash actual = tabla[i];
            if (actual == null) {
                sb.append("vacia");
            } else {
                while (actual != null) {
                    sb.append("(").append(actual.clave).append(": ").append(actual.valor).append(")");
                    if (actual.siguiente != null) {
                        sb.append(" -> ");
                    }
                    actual = actual.siguiente;
                }
            }
            System.out.println(sb.toString());
        }
        System.out.println("Elementos: " + cantidadElementos + " | Factor de carga lambda: " + String.format(Locale.US, "%.2f", calcularFactorCarga()));
    }
}
