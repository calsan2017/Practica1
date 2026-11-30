package Laboral.dao;

/*
 * PATRÓN FACTORY:
 * Centraliza la creación del objeto que accede a los datos de empleados.
 */
public class EmpleadoDAOFactory {

    private EmpleadoDAOFactory() {
        // No hace falta crear objetos de esta clase.
    }

    public static EmpleadoDAO crearEmpleadoDAO() {
        return new EmpleadoDAO();
    }
}
