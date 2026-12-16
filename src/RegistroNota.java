import java.util.Locale;

public class RegistroNota {
    private final String estudiante;
    private final double nota;

    public RegistroNota(String estudiante, double nota) {
        this.estudiante = estudiante;
        this.nota = nota;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public double getNota() {
        return nota;
    }

    @Override
    public String toString() {
        return estudiante + " (" + String.format(Locale.US, "%.1f", nota) + ")";
    }
}
