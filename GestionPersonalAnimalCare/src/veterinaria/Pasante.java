package veterinaria;

public class Pasante {
    private int horasDePractica;

    public Pasante(int horasDePractica) {
        this.horasDePractica = horasDePractica;
    }
    public String describir() {
        return "Soy un pasante en formación en la clínica AnimalCare.";
    }

    public int calcularPago() {
        return horasDePractica * 8000;
    }

    public int getHorasDePractica() {
        return horasDePractica;
    }

    public void setHorasDePractica(int horasDePractica) {
        this.horasDePractica = horasDePractica;
    }
}

