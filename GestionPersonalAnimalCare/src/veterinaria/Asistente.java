package veterinaria;

public class Asistente {
    private int turnosTrabajados;
    private double pagoPorTurno;

    public Asistente(int turnosTrabajados, double pagoPorTurno) {
        this.turnosTrabajados = turnosTrabajados;
        this.pagoPorTurno = pagoPorTurno;
    }
    public String describir() {
        return "Soy un asistente veterinario.";
    }

    public double calcularPago() {
        return turnosTrabajados * pagoPorTurno;
    }
    public void prepararEquipo() {
        System.out.println("El asistente preparó el equipo médico.");
    }

    public int getTurnosTrabajados() {
        return turnosTrabajados;
    }

    public void setTurnosTrabajados(int turnosTrabajados) {
        this.turnosTrabajados = turnosTrabajados;
    }

    public double getPagoPorTurno() {
        return pagoPorTurno;
    }

    public void setPagoPorTurno(double pagoPorTurno) {
        this.pagoPorTurno = pagoPorTurno;
    }
}
