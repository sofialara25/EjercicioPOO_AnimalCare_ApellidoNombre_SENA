package veterinaria;

import java.util.Collections;
import java.util.Scanner;

public class Veterinario {
    private String especialidad;
    private double salarioBase;

        public Veterinario(String especialidad, double salarioBase) {
            this.salarioBase = salarioBase;
        }

        public String describir() {
            return "Soy un veterinario especializado en" + especialidad;
        }
        public String calcularPago() {
            return "Pago mensual: $" + salarioBase * 1.10;
        }

        public String generarReporte() {
            return "Reporte del Veterinario: todo en orden.";
        }
}