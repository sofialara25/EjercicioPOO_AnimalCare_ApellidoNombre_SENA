package veterinaria;

import java.time.LocalDate;

public class AbstractaPersona {

    public abstract class Persona {

        public String nombre;
        public String identificacion;
        public int edad;

        public Persona(String nombre, String identificacion, int edad) {
            this.nombre = nombre;
            this.identificacion = identificacion;
            this.edad = edad;
        }
        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getIdentificacion() {
            return identificacion;
        }

        public void setIdentificacion(String identificacion) {
            this.identificacion = identificacion;
        }

        public int getEdad() {
            return edad;
        }

        public void setEdad(int edad) {
            this.edad = edad;
        }

        public abstract String describir();
        public abstract double calcularPago();
    }

}