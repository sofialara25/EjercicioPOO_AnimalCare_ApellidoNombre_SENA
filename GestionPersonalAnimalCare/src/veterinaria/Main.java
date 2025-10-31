package veterinaria;
import java.util.Collections;
import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Registro de Veterinario ===");
        System.out.print("Nombre: ");
        String nomVet = sc.nextLine();

        System.out.print("Edad: ");
        int edadVet = sc.nextInt();

        System.out.print("Salario base: ");
        double salario = sc.nextDouble();
        sc.nextLine();
        System.out.println("\n=== Registro de Asistente ===");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.print("Horas trabajadas: ");
        int horas = sc.nextInt();

        System.out.print("Pago por hora: ");
        double pagoHora = sc.nextDouble();
        sc.nextLine();

        Asistente asist = new Asistente(nombre, edad, horas, pagoHora);
        System.out.println("\n=== Registro de Pasante ===");
        System.out.print("Nombre: ");
        String nomPas = sc.nextLine();

        System.out.print("Edad: ");
        int edadPas = sc.nextInt();

        System.out.print("Días de práctica: ");
        int dias = sc.nextInt();
        sc.nextLine();

       sc.close();
    }
}
