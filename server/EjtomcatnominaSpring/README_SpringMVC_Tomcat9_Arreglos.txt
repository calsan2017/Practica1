ARREGLOS: CSS Y CONEXION MARIADB (Tomcat 9)
CSS: WebConfig registra /estilos.css para que DispatcherServlet pueda servir el recurso estático ubicado en la raíz webapp.
MARIADB: revisa URL, USUARIO y PASSWORD en Laboral/util/Conexion.java. URL jdbc:mariadb://localhost:3306/gestion_nominas; usuario root y password configurada actualmente 123456 (ajustar a la real).
La base gestion_nominas y tablas empleados/nominas deben existir. Ejecuta src/main/resources/gestion_nominas_web.sql en MariaDB si falta.
SQLException se imprime en consola Tomcat para facilitar el diagnóstico.
Compilar: mvn clean package. Desplegar target/tomcat_gestion.war en Tomcat 9 con Java 17.
