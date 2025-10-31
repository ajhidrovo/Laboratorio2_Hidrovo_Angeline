package com.company.main;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Clase principal del sistema de gestión de inventario.
 * Permite registrar un producto alimenticio, mostrar su información
 * y realizar la venta de unidades solicitadas por el usuario.
  */
public class Main {

    /**
     * Solicita los datos del producto al usuario, valida las entradas,
     * registra el producto alimenticio y permite vender una cantidad ingresada.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     * @throws InventarioException si ocurre un error general en inventario
     */
    public static void main(String[] args) throws InventarioException {
        Scanner scanner = new Scanner(System.in);

        // Se crea un objeto producto inicializado vacío
        ProductoAlimenticio producto = new ProductoAlimenticio("", "", 0, 0, "");

        try {
            System.out.println("=== GESTION DE INVENTARIO ===");
            System.out.println("Registro de Producto Alimenticio");

            System.out.print("Ingrese el codigo del producto: ");
            producto.setCodigo(scanner.nextLine());

            System.out.print("Ingrese el nombre del producto: ");
            producto.setNombre(scanner.nextLine());

            System.out.print("Ingrese el precio del producto: ");
            producto.setPrecio(scanner.nextDouble());

            System.out.print("Stock inicial: ");
            producto.setStock(scanner.nextInt());
            scanner.nextLine(); 

            System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
            producto.setFechaDeCaducidad(scanner.nextLine());

            System.out.println("\n=== PRODUCTO REGISTRADO ===");
            System.out.println(producto);
            producto.mostrarInfoCompleja();

            System.out.print("\nCuantas unidades desea comprar?: ");
            int cantidad = scanner.nextInt();

            producto.Vender(cantidad);
            System.out.println("Venta exitosa. Nuevo stock: " + producto.getStock());

        } catch (StockInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());

        } catch (InputMismatchException e) {
            System.out.println("Ingrese un numero valido.");

        } finally {
            scanner.close();
        }

        System.out.println("\nTotal productos creados: " + Producto.getContadorProductos());
    }
}
