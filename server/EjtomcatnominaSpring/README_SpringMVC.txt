CAMBIOS PARA AÑADIR SPRING MVC
- Se mantiene DAO, modelo, conexión, SQL, estilos y JSP existentes.
- ControladorServlet se sustituye por ControladorSpring con @Controller y mappings por parámetro accion.
- WebConfig configura Spring MVC y el resolvedor de vistas JSP.
- WebInitializer registra DispatcherServlet sin web.xml.
- pom.xml añade Spring Web MVC 6.2.8.

Requisitos: Java 17 y Tomcat 10.1 (Jakarta).
Abrir como proyecto Maven en IntelliJ, esperar la descarga de dependencias y ejecutar mvn clean package.
Desplegar tomcat_gestion.war en Tomcat 10.1.
La URL de inicio es /tomcat_gestion/index.jsp. Las acciones conservan la ruta /controlador?accion=...
