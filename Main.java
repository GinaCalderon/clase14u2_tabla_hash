public class Main {
    public static void main(String[] args) {
        TablaHashBasica directorio = new TablaHashBasica(7);

        directorio.insertar("EST-101", "Laura Gomez");
        directorio.insertar("EST-102", "Diego Paredes");
        directorio.insertar("EST-105", "Sofia Vera");

        directorio.mostrarTabla();

        System.out.println("Buscar EST-102: " + directorio.buscar("EST-102"));
        System.out.println("Buscar EST-999: " + directorio.buscar("EST-999"));
        System.out.println("Eliminar EST-101: " + directorio.eliminar("EST-101"));

        directorio.insertar("EST-001", "Paulina Balladares");
        directorio.insertar("EST-002", "Gina Calderon");
        directorio.insertar("EST-003", "Nayeli Cordoba");

        System.out.println("\n--- Pruebas realizadas en clase ---");
        System.out.println("Tabla actualizada:");
        directorio.mostrarTabla();

        System.out.println("Buscar EST-005: " + directorio.buscar("EST-005"));
        System.out.println("Buscar EST-001: " + directorio.buscar("EST-001"));

        System.out.println("Eliminar EST-002: " + directorio.eliminar("EST-002"));

        System.out.println("\nTabla despues de eliminar EST-002:");
        directorio.mostrarTabla();
    }
}
