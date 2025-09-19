//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
        // Inventario
        static final int MAX = 100;
        static Producto[] inventario = new Producto[MAX];
        static int cantidadProductos = 0;
        static double ventasTotales = 0.0;

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int opcion;

            // do-while mantiene activo
            do {
                mostrarMenu();
                opcion = leerEntero(sc, "Elige una opción: ");

                switch (opcion) {
                    case 1: registrarProducto(sc); break;
                    case 2: mostrarInventario(); break;
                    case 3: venderProducto(sc); break;
                    case 4: mostrarVentasTotales(); break;
                    case 0: System.out.println("Saliendo... ¡Gracias!"); break;
                    default: System.out.println("Opción no válida.");
                }
            } while (opcion != 0);

            sc.close();
        }

        static void mostrarMenu() {
            System.out.println("\n=== SISTEMA DE TIENDA ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Vender producto");
            System.out.println("4. Mostrar ventas totales");
            System.out.println("0. Salir");
        }

        // while valida numeros enteros
        static int leerEntero(Scanner sc, String msg) {
            System.out.print(msg);
            while (!sc.hasNextInt()) {
                System.out.print("Ingresa un número entero: ");
                sc.next(); // entrada inválida
            }
            int val = sc.nextInt();
            sc.nextLine();
            return val;
        }

        static double leerDouble(Scanner sc) {
            System.out.print("Precio: ");
            while (!sc.hasNextDouble()) {
                System.out.print("Ingresa un número (ej. 15.50): ");
                sc.next();
            }
            double val = sc.nextDouble();
            sc.nextLine();
            return val;
        }

        static void registrarProducto(Scanner sc) {
            if (cantidadProductos >= MAX) {
                System.out.println("Inventario lleno.");
                return;
            }
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();

            double precio = leerDouble(sc);
            int cantidad = leerEntero(sc, "Cantidad: ");

            inventario[cantidadProductos] = new Producto(nombre, precio, cantidad);
            cantidadProductos++;
            System.out.println("Producto registrado.");
        }

        static void mostrarInventario() {
            if (cantidadProductos == 0) {
                System.out.println("No hay productos.");
                return;
            }
            System.out.println("\n#  Nombre                Precio   Cantidad");
            // for para recorrer el arreglo
            for (int i = 0; i < cantidadProductos; i++) {
                Producto p = inventario[i];
                System.out.printf("%-3d%-21s$%7.2f   %5d%n",
                        i, p.getNombre(), p.getPrecio(), p.getCantidad());
            }
        }

        // while buscar nombre
        static int buscarProductoPorNombre(String nombre) {
            int i = 0;
            while (i < cantidadProductos) {
                if (inventario[i].getNombre().equalsIgnoreCase(nombre)) {
                    return i;
                }
                i++;
            }
            return -1;
        }

        static void venderProducto(Scanner sc) {
            if (cantidadProductos == 0) {
                System.out.println("No hay productos para vender.");
                return;
            }
            mostrarInventario();

            System.out.print("Escribe el nombre del producto a vender: ");
            String nombre = sc.nextLine().trim();

            int idx = buscarProductoPorNombre(nombre);
            if (idx == -1) {
                System.out.println("Producto no encontrado.");
                return;
            }

            Producto p = inventario[idx];
            int qty = leerEntero(sc, "Cantidad a vender: ");

            if ((qty <= 0) || (qty > p.getCantidad())) {
                System.out.println("Cantidad no disponible.");
                return;
            }

            double subtotal = p.getPrecio() * qty;
            double descuento = calcularDescuento(subtotal);
            double total = subtotal - descuento;

            // Actualizar inventario y ventas
            p.setCantidad(p.getCantidad() - qty);
            ventasTotales += total;

            System.out.printf("Subtotal: $%.2f  Descuento: $%.2f  TOTAL: $%.2f%n",
                    subtotal, descuento, total);
        }

        // Regla simple de descuento
        static double calcularDescuento(double subtotal) {
            if (subtotal >= 1000) return subtotal * 0.15; // 15%
            if (subtotal >= 500)  return subtotal * 0.10; // 10%
            return 0.0;
        }

        static void mostrarVentasTotales() {
            System.out.printf("Ventas totales acumuladas: $%.2f%n", ventasTotales);
        }
    }
