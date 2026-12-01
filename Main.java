public class Main {
    public static void main(String[] args) {
        TablaHashEncadenada directorio = new TablaHashEncadenada(5);

        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");

        directorio.mostrarTabla();
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        // Colisiones: "D0" cae en la cubeta 1 junto a "C1";
        // "E2" cae en la cubeta 4 junto a "A1" y "B0"
        System.out.println("\n--- Insertar D0 y E2 (colisiones) ---");
        directorio.insertar("D0", "Diego Mora");
        directorio.insertar("E2", "Elena Paz");
        directorio.mostrarTabla();

        // Clave existente: solo se actualiza el valor, no se agrega un nodo nuevo
        System.out.println("\n--- Actualizar A1 ---");
        directorio.insertar("A1", "Ana Torres Lopez");
        System.out.println("Buscar A1: " + directorio.buscar("A1"));

        // Eliminar B0, que está en medio de la cadena de la cubeta 4
        System.out.println("\n--- Eliminar B0 ---");
        System.out.println("Eliminado B0: " + directorio.eliminar("B0"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        System.out.println("\n--- Tabla final ---");
        directorio.mostrarTabla();
    }
}
