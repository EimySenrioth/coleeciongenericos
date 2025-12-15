public class AppEjemploGenericos {
    public static void main(String[] args) {

        // Crear un objeto de tipo String
        ModeloGenerico<String> Juan = new ModeloGenerico<>("Juan");
        System.out.println("Nombre inicial: " + Juan.getCampo1());
        Juan.setCampo1("Pedro");
        System.out.println("Nombre cambiado: " + Juan.getCampo1());

        System.out.println();

        // Crear un objeto de tipo Integer
        ModeloGenerico<Integer> Numero = new ModeloGenerico<>(1);
        System.out.println("Número inicial: " + Numero.getCampo1());
        Numero.setCampo1(2);
        System.out.println("Número modificado: " + Numero.getCampo1());

        System.out.println();

        // Crear un objeto de tipo Empleado
        ModeloGenerico<Empleado> Empl = new ModeloGenerico<>(
                new Empleado(12345, "Pedro", "Abasolo 23"));
        System.out.println("Empleado inicial: " + Empl.getCampo1().getDatos());

        Empl.setCampo1(new Empleado(54321, "Pedro", "Infernum"));
        System.out.println("Empleado modificado: " + Empl.getCampo1().getDatos());
    }
}