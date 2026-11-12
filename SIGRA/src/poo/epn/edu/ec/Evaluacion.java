package poo.epn.edu.ec;

public class Evaluacion {


	 // atributos
    private int idEvaluacion;
    private String nombre;
    private double porcentaje;
    private int numeroBimestre;

    // constructor por defecto
    public Evaluacion() {
        this.idEvaluacion = 1;
        this.nombre = "Evaluacion general";
        this.porcentaje = 10;
        this.numeroBimestre = 1;
    }

    // constructor personalizado
    public Evaluacion(int idEvaluacion, String nombre,
            double porcentaje, int numeroBimestre) {

        if (idEvaluacion > 0 && nombre != null && !nombre.isBlank()
                && porcentaje > 0 && porcentaje <= 100
                && (numeroBimestre == 1 || numeroBimestre == 2)) {

            this.idEvaluacion = idEvaluacion;
            this.nombre = nombre;
            this.porcentaje = porcentaje;
            this.numeroBimestre = numeroBimestre;

        } else {
            throw new IllegalArgumentException("Datos de evaluacion incorrectos");
        }
    }

    // metodo calcular aporte
    public double calcularAporte(double nota) {
        if (nota >= 0 && nota <= 20) {
            return nota * (porcentaje / 100);
        }
        return 0;
    }

    // getters y setters

    public int getIdEvaluacion() {
        return this.idEvaluacion;
    }

    public void setIdEvaluacion(int idEvaluacion) {
        if (idEvaluacion > 0) {
            this.idEvaluacion = idEvaluacion;
        }
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public double getPorcentaje() {
        return this.porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            this.porcentaje = porcentaje;
        }
    }

    public int getNumeroBimestre() {
        return this.numeroBimestre;
    }

    public void setNumeroBimestre(int numeroBimestre) {
        if (numeroBimestre == 1 || numeroBimestre == 2) {
            this.numeroBimestre = numeroBimestre;
        }
    }
}
