package Laboral.controlador;

import Laboral.modelo.EmpleadoWeb;
import Laboral.dao.EmpleadoDAO;
import Laboral.dao.EmpleadoDAOFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/controlador")
public class ControladorSpring {
    private static final int[] SUELDO_BASE = {50000,70000,90000,110000,130000,150000,170000,190000,210000,230000};

    @RequestMapping
    public String inicio(@RequestParam(required=false) String accion) {
        return (accion == null || accion.isEmpty()) ? "redirect:/index.jsp" : "redirect:/controlador?accion=listar";
    }

    @RequestMapping(params="accion=listar")
    public ModelAndView listar() {
        try { ModelAndView mv=new ModelAndView("empleados"); mv.addObject("empleados",EmpleadoDAOFactory.crearEmpleadoDAO().listar()); return mv; }
        catch(SQLException e){ e.printStackTrace(); return error("No se han podido consultar los empleados. Revisa la conexión con MariaDB."); }
    }
    @RequestMapping(params="accion=formularioBuscar") public String formularioBuscar(){ return "buscarEmpleados"; }
    @RequestMapping(params="accion=buscar")
    public ModelAndView buscar(@RequestParam String valor,@RequestParam String campo){
        try { ModelAndView mv=new ModelAndView("resultadosBusqueda"); mv.addObject("busqueda",valor); mv.addObject("empleados",EmpleadoDAOFactory.crearEmpleadoDAO().buscar(campo,valor)); return mv; }
        catch(SQLException e){ e.printStackTrace(); return error("No se ha podido realizar la búsqueda. Revisa la conexión con MariaDB."); }
    }
    @RequestMapping(params="accion=formularioEditar")
    public ModelAndView formularioEditar(@RequestParam int id){
        try { EmpleadoWeb e=EmpleadoDAOFactory.crearEmpleadoDAO().obtener(id); if(e==null)return error("No existe ese empleado."); ModelAndView mv=new ModelAndView("editarEmpleado"); mv.addObject("empleado",e);return mv; }
        catch(SQLException e){e.printStackTrace();return error("No se ha podido cargar el empleado. Revisa la conexión con MariaDB.");}
    }
    @RequestMapping(params="accion=guardar")
    public ModelAndView guardar(@RequestParam int id,@RequestParam String sexo,@RequestParam int categoria,@RequestParam int anyos){
        if(sexo==null)return error("Debes seleccionar el sexo."); sexo=sexo.trim().toLowerCase();
        if(!(sexo.equals("m")||sexo.equals("f"))||categoria<1||categoria>10||anyos<0)return error("Revisa los datos. Sexo: m o f; categoría: 1-10; años: 0 o más.");
        try { EmpleadoDAO dao=EmpleadoDAOFactory.crearEmpleadoDAO(); EmpleadoWeb actual=dao.obtener(id); if(actual==null)return error("No existe ese empleado.");
            EmpleadoWeb e=new EmpleadoWeb(id,actual.getNombre(),actual.getDni(),sexo,categoria,anyos); int sueldo=SUELDO_BASE[categoria-1]+5000*anyos; dao.actualizar(e,sueldo); return new ModelAndView("redirect:/controlador?accion=listar"); }
        catch(SQLException e){e.printStackTrace();return error("No se han podido guardar los cambios. Revisa la conexión con MariaDB.");}
    }
    @RequestMapping(params="accion=formularioSalario") public String formularioSalario(){return "salario";}
    @RequestMapping(params="accion=salario")
    public ModelAndView salario(@RequestParam(required=false) String dni){
        ModelAndView mv=new ModelAndView("resultadoSalario");
        if(dni==null||dni.trim().isEmpty()){mv.addObject("mensaje","Escribe un DNI para realizar la búsqueda.");return mv;}
        try { EmpleadoDAO.NominaDatos n=EmpleadoDAOFactory.crearEmpleadoDAO().buscarNomina(dni.trim()); if(n==null)mv.addObject("mensaje","No se ha encontrado una nómina para ese DNI.");else{mv.addObject("nombre",n.getNombre());mv.addObject("dni",n.getDni());mv.addObject("sueldo",n.getSueldo());mv.addObject("fecha",n.getFecha());}return mv; }
        catch(SQLException e){e.printStackTrace();return error("No se ha podido consultar el salario. Revisa la conexión con MariaDB.");}
    }
    private ModelAndView error(String mensaje){ModelAndView mv=new ModelAndView("error");mv.addObject("mensajeError",mensaje);return mv;}
}
