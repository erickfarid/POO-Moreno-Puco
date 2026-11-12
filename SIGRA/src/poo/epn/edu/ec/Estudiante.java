package poo.epn.edu.ec;


public class Estudiante {

	 // atributos
    private int idEstudiante;
    private String nombres;
    private String apellidos;

    // constructor por defecto
    public Estudiante() {
        this.idEstudiante = 1;
        this.nombres = "Sin nombre";
        this.apellidos = "Sin apellido";
    }

    // constructor personalizado
    public Estudiante(int idEstudiante, String nombres, String apellidos) {
        if (idEstudiante > 0 && nombres != null && !nombres.isBlank()
                && apellidos != null && !apellidos.isBlank()) {
            this.idEstudiante = idEstudiante;
            this.nombres = nombres;
            this.apellidos = apellidos;
        } else {
            throw new IllegalArgumentException("Datos del estudiante incorrectos");
        }
    }

    // metodo consultar datos
    public void consultarDatos() {
        System.out.println("Estudiante: " + nombres + " " + apellidos);
        System.out.println("ID: " + idEstudiante);
    }

    // getters y setters

    public int getIdEstudiante() {
        return this.idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        if (idEstudiante > 0) {
            this.idEstudiante = idEstudiante;
        }
    }

    public String getNombres() {
        return this.nombres;
    }

    public void setNombres(String nombres) {
        if (nombres != null && !nombres.isBlank()) {
            this.nombres = nombres;
        }
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public void setApellidos(String apellidos) {
        if (apellidos != null && !apellidos.isBlank()) {
            this.apellidos = apellidos;
        }
    }
}
