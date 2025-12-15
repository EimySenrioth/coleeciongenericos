public class AppMetodosGenericos {

    // Método genérico que devuelve la longitud del arreglo como String
    public static <T> String longitudArregloGenerico(T[] arreglo) {
        if (arreglo == null) {
            return "El arreglo es null";
        }
        return "El arreglo tiene " + arreglo.length + " Elementos";
    }

    // Método genérico que devuelve el menor elemento (usa Comparable)
    public static <T extends Comparable<T>> T getMenor(T[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            return null;
        }
        T Menor = arreglo[0];
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i].compareTo(Menor) < 0) {
                Menor = arreglo[i];
            }
        }
        return Menor;
    }

    public static void main(String[] args) {
        String[] ArregloString = {"Juan", "Pedro", "Petra"};
        Integer[] ArregloInteger = {22, 5, 4, 6, 7};
        Empleado[] ArregloEmpleado = {
            new Empleado(11, "Juan", "Dir1"),
            new Empleado(344, "Juan", "Dir11"),
            new Empleado(2, "Ana", "Dir2")
        };

        // Se invoca el método que devuelve la longitud del arreglo
        System.out.println(longitudArregloGenerico(ArregloString));
        System.out.println(longitudArregloGenerico(ArregloInteger));
        System.out.println(longitudArregloGenerico(ArregloEmpleado));

        System.out.println();

        // Se invoca un método con retorno genérico
        System.out.println("El menor es: " + getMenor(ArregloString));
        System.out.println("El menor es: " + getMenor(ArregloInteger));
        System.out.println("El menor es: " + getMenor(ArregloEmpleado));
    }
}