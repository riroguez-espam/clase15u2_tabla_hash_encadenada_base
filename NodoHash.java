public class NodoHash {
    String clave;
    String valor;
    NodoHash siguiente;

    public NodoHash(String clave, String valor) {
        this.clave = clave;
        this.valor = valor;
        this.siguiente = null;
    }
}
