package com.mycompany.semana02_tareagrupal;

import java.util.Scanner;

public class boletodeViaje {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su DNI: ");
        String dni = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        // Datos del viaje
        System.out.print("Origen: ");
        String origen = sc.nextLine();

        System.out.print("Destino: ");
        String destino = sc.nextLine();

        System.out.print("Fecha de viaje (dd/mm/aaaa): ");
        String fecha = sc.nextLine();

        System.out.print("Hora de salida (HH:MM): ");
        String hora = sc.nextLine();

        System.out.print("Número de asiento: ");
        String asiento = sc.nextLine();

        System.out.print("Precio del boleto (S/.): ");
        double precio = sc.nextDouble();

        // Imprimir boleto
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              BOLETO DE VIAJE INTERPROVINCIAL");
        System.out.println("=".repeat(50));
        System.out.println("Pasajero: " + nombre.toUpperCase());
        System.out.println("DNI: " + dni);
        System.out.println("Edad: " + edad + " años");
        System.out.println("\nRuta: " + origen + " → " + destino);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora salida: " + hora);
        System.out.println("Asiento: " + asiento);
        System.out.println("\nPrecio: S/. " + String.format("%.2f", precio));
        System.out.println("=".repeat(50));
        System.out.println("¡GRACIAS POR ELEGIRNOS! BUEN VIAJE");
        System.out.println("=".repeat(50));
    }
}
