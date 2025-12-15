public class Empleado implements Comparable<Empleado> {
    int codigo;
    String Nombre, Direccion;

    public Empleado(int codigo, String Nombre, String Direccion) {
        this.codigo = codigo;
        this.Nombre = Nombre;
        this.Direccion = Direccion;
    }

    public String getDatos() {
        return "Codigo: " + codigo + "\tNombre: " + Nombre + "\tDireccion: " + Direccion;
    }

    @Override
    public String toString() {
        return "Empleado{" + "codigo=" + codigo + ", Nombre=" + Nombre + ", Direccion=" + Direccion + '}';
    }

    @Override
    public int compareTo(Empleado o) {
        // Comparación por código (la más común en este tipo de ejercicios)
        if (this.codigo < o.codigo) {
            return -1;
        } else if (this.codigo > o.codigo) {
            return 1;
        } else {
            return 0;
        }

        // Si prefieres comparar por nombre:
        // return this.Nombre.compareTo(o.Nombre);
    }
}