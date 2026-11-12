package poo.epn.edu.ec;

public class Prueba_validacion {

	 public static void main(String[] args) {

	        System.out.println("================================");
	        System.out.println(" PRUEBAS DE LA CLASE ESTUDIANTE");
	        System.out.println("================================");

	        // crear objeto estudiante
	        Estudiante estudiante = new Estudiante(1, "Erick", "Puco");

	        // prueba exitosa: modificar mediante setter
	        estudiante.setNombres("Steven");

	        System.out.println("Prueba exitosa:");
	        System.out.println("Nuevo nombre: " + estudiante.getNombres());

	        // prueba fallida: intentar modificar con un dato incorrecto
	        estudiante.setIdEstudiante(-5);

	        System.out.println("Prueba fallida:");
	        System.out.println("ID actual: " + estudiante.getIdEstudiante());

	        // prueba fallida: constructor con datos incorrectos
	        try {
	            Estudiante estudiante2 = new Estudiante(-2, "", "");
	        } catch (IllegalArgumentException e) {
	            System.out.println("Constructor rechazado: " + e.getMessage());
	        }

	        // intento de acceso directo (descomentar para probar)
	        // estudiante.nombres = "Pedro";


	        System.out.println("\n================================");
	        System.out.println(" PRUEBAS DE LA CLASE EVALUACION");
	        System.out.println("================================");

	        // crear objeto evaluacion
	        Evaluacion evaluacion = new Evaluacion(1, "Deberes", 20, 1);

	        // prueba exitosa: modificar mediante setter
	        evaluacion.setPorcentaje(30);

	        System.out.println("Prueba exitosa:");
	        System.out.println("Nuevo porcentaje: " + evaluacion.getPorcentaje());

	        // prueba fallida: intentar colocar un porcentaje incorrecto
	        evaluacion.setPorcentaje(150);

	        System.out.println("Prueba fallida:");
	        System.out.println("Porcentaje actual: " + evaluacion.getPorcentaje());

	        // prueba fallida: constructor con datos incorrectos
	        try {
	            Evaluacion evaluacion2 = new Evaluacion(-1, "", 150, 3);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Constructor rechazado: " + e.getMessage());
	        }

	        // intento de acceso directo (descomentar para probar)
	        // evaluacion.porcentaje = 150;


	        System.out.println("\n================================");
	        System.out.println(" FIN DE LAS PRUEBAS");
	        System.out.println("================================");
	    }
}
