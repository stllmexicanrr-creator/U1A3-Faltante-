/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bodegita;

/**
 *
 * @author Manuel Soto (Stll)
 */
// Clase GestorProductos.java
import java.util.Scanner;

public class Bodegita {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Creamos un arreglo de 10 productos
        Producto[] productos = new Producto[10];
        int opcion;
        boolean productosIngresados = false; // Bandera para verificar si ya se ingresaron productos

        do {
            System.out.println("****************************************");
            System.out.println("\n--- Menú de Gestión de Productos ---");
            System.out.println("1. Dar de alta 10 productos");
            System.out.println("2. Mostrar productos (orden de ingreso)");
            System.out.println("3. Mostrar productos (orden inverso)");
            System.out.println("4. Salir");
            System.out.println("Elige una opción: ");
            System.out.println("****************************************");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Ingreso de productos ---");
                    for (int i = 0; i < productos.length; i++) {
                        System.out.print("Ingresa el nombre del producto " + (i + 1) + ": ");
                        String nombre = scanner.nextLine();
                        System.out.print("Ingresa el precio del producto " + (i + 1) + ": ");
                        double precio = scanner.nextDouble();
                        scanner.nextLine(); // Consumir el salto de línea
                        productos[i] = new Producto(nombre, precio);
                    }
                    productosIngresados = true;
                    System.out.println("¡Productos ingresados correctamente!");
                    break;
                case 2:
                    if (productosIngresados) {
                        System.out.println("\n--- Productos en orden de ingreso ---");
                        for (int i = 0; i < productos.length; i++) {
                            System.out.println((i + 1) + ". " + productos[i].toString());
                        }
                    } else {
                        System.out.println(" Primero debes dar de alta los productos (Opción 1).");
                    }
                    break;
                case 3:
                    if (productosIngresados) {
                        System.out.println("\n--- Productos en orden inverso ---");
                        // Recorremos el arreglo desde el último elemento (9) hasta el primero (0)
                        for (int i = productos.length - 1; i >= 0; i--) {
                            System.out.println((productos.length - i) + ". " + productos[i].toString());
                        }
                    } else {
                        System.out.println(" Primero debes dar de alta los productos (Opción 1).");
                    }
                    break;
                case 4:
                    System.out.println("? Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println(" Opción no válida. Por favor, elige una opción del 1 al 4.");
            }
        } while (opcion != 4);

        scanner.close();
    }

    private static class Producto {

        public Producto() {
        }

        private Producto(String nombre, double precio) {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }
}