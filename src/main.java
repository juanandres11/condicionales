
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ESTUDIANTES
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese su sexo (Masculino/Femenino): ");
        String sexo = sc.nextLine();

        // Mostrar datos
        System.out.println("\n -Datos Ingresados-");
        System.out.println("Nombre completo: " + nombre + " " + apellido);
        System.out.println("Edad: " + edad);
        System.out.println("Sexo: " + sexo);

        // Evaluar edad
        if (edad >= 18) {
            System.out.println("Es mayor de edad ");
        } else {
            System.out.println("Es menor de edad ");
        }

        // Evaluar sexo
        if (sexo.equalsIgnoreCase("Masculino")) {
            System.out.println("Es un Hombre ");
        } else {
            System.out.println("Es una Mujer ");
        }

        sc.close();
    }
    
}
