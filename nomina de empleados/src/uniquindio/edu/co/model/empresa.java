package uniquindio.edu.co.model;
import java.util.List;

public class empresa {
    private  String nombre;

    public List <Empleado> listaEmpleados;

    /**
     * @param listaEmpleados
     * @param nombre
     */

    public empresa(List<Empleado> listaEmpleados, String nombre) {
        this.listaEmpleados = listaEmpleados;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    @Override
    public String toString() {
        return "empresa{" +
                "nombre='" + nombre + '\'' +
                ", listaEmpleados=" + listaEmpleados +
                '}';
    }
}
