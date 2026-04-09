package com.mycompany.semana02_tareagrupal;

import java.util.Scanner;

public class facturaComercial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Datos de la empresa emisora
        System.out.print("Nombre de la empresa: ");
        String empresa = sc.nextLine();

        System.out.print("RUC: ");
        String ruc = sc.nextLine();

        System.out.print("Dirección empresa: ");
        String direccionEmpresa = sc.nextLine();

        // Datos del cliente
        System.out.print("Nombre/Razón social cliente: ");
        String cliente = sc.nextLine();

        System.out.print("RUC/DNI cliente: ");
        String rucCliente = sc.nextLine();

        System.out.print("Dirección cliente: ");
        String direccionCliente = sc.nextLine();

        // Datos de la factura
        System.out.print("Número de factura: ");
        String numFactura = sc.nextLine();

        System.out.print("Fecha de emisión (dd/mm/aaaa): ");
        String fecha = sc.nextLine();

        // Productos fijos (3 productos)
        System.out.println("\n--- DATOS DE 3 PRODUCTOS ---");

        System.out.print("Producto 1: ");
        String prod1 = sc.nextLine();
        System.out.print("Cant. P1: ");
        int cant1 = sc.nextInt();
        System.out.print("P/U P1 (S/.): ");
        double pu1 = sc.nextDouble();
        sc.nextLine();

        System.out.print("Producto 2: ");
        String prod2 = sc.nextLine();
        System.out.print("Cant. P2: ");
        int cant2 = sc.nextInt();
        System.out.print("P/U P2 (S/.): ");
        double pu2 = sc.nextDouble();
        sc.nextLine();

        System.out.print("Producto 3: ");
        String prod3 = sc.nextLine();
        System.out.print("Cant. P3: ");
        int cant3 = sc.nextInt();
        System.out.print("P/U P3 (S/.): ");
        double pu3 = sc.nextDouble();
        sc.nextLine();

        double subtotal1 = cant1 * pu1;
        double subtotal2 = cant2 * pu2;
        double subtotal3 = cant3 * pu3;
        double total = subtotal1 + subtotal2 + subtotal3;
        double igv = total * 0.18;
        double totalFinal = total + igv;

        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    FACTURA COMERCIAL");
        System.out.println("=".repeat(60));
        System.out.println("EMPRESA: " + empresa.toUpperCase());
        System.out.println("RUC: " + ruc + "   " + direccionEmpresa);
        System.out.println("\nCLIENTE: " + cliente);
        System.out.println("RUC/DNI: " + rucCliente + "   " + direccionCliente);
        System.out.println("\nFACTURA N° " + numFactura + "   FECHA: " + fecha);
        System.out.println("=".repeat(60));
        System.out.println("DESCRIPCIÓN     CANT   P/U     SUBTOTAL");
        System.out.println("=".repeat(60));
        System.out.printf("%-12s %4d  %7.2f  %9.2f%n", prod1, cant1, pu1, subtotal1);
        System.out.printf("%-12s %4d  %7.2f  %9.2f%n", prod2, cant2, pu2, subtotal2);
        System.out.printf("%-12s %4d  %7.2f  %9.2f%n", prod3, cant3, pu3, subtotal3);
        System.out.println("=".repeat(60));
        System.out.println("SUBTOTAL:     S/. " + String.format("%.2f", total));
        System.out.println("IGV 18%:      S/. " + String.format("%.2f", igv));
        System.out.println("=".repeat(60));
        System.out.println("TOTAL:        S/. " + String.format("%.2f", totalFinal));
        System.out.println("=".repeat(60));
        System.out.println("¡GRACIAS POR SU COMPRA!");
    }
}
