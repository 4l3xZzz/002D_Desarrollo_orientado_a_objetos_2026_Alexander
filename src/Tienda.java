
import java.util.ArrayList;
import java.util.Scanner;

public class Tienda {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<ProductoFisico> coleccionjuegosfisicos = new ArrayList<>();
    static ArrayList<ProductoDigital> coleccionjuegosdigitales = new ArrayList<>();

    static ArrayList<ProductoFisico> ventascoleccionjuegosfisicos = new ArrayList<>();
    static ArrayList<ProductoDigital> ventascoleccionjuegosdigitales = new ArrayList<>();

    public static void main(String[] args) {

        mostrarMenu();
    }

    static void mostrarMenu() {

        boolean mostrar_menu = true;

        while (mostrar_menu) {
            System.out.println("======== Bienvenido a GAMES PULENTOS ========");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Listar Inventario");
            System.out.println("3. Buscar Producto por Nombre");
            System.out.println("4. Vender Producto");
            System.out.println("5. Resumen Ventas");
            System.out.println("6. Salir");
            System.out.println("7. Precargar Datos de Prueba");

            System.out.println("Ingrese su opción");

            String opcion_menu = sc.nextLine();

            switch (opcion_menu) {
                case "1":
                    registrarProducto();
                    break;

                case "2":
                    listarProductos();
                    break;

                case "3":
                    buscarProductoPorNombre();
                    break;

                case "4":
                    venderProducto();
                    break;

                case "5":
                    resumenVentas();
                    break;
                case "6":
                    System.out.println("Hasta luegoooo!!!!! C:");
                    mostrar_menu = false;
                    break;

                case "7":
                    precargarDatos();
                    break;

                default:
                    System.out.println("Ingrese una opción válida");
                    break;
            }

        }
    }

    static void resumenVentas() {

    System.out.println("===== RESUMEN DE VENTAS =====");
    if (ventascoleccionjuegosfisicos.isEmpty()) {
        System.out.println("No se han vendido juegos fisicos :C");
    } else{
    System.out.println("JUEGOS FÍSICOS VENDIDOS:");

    for (ProductoFisico producto : ventascoleccionjuegosfisicos) {
        System.out.println(producto.getNombre() + " - $" + producto.calcularPrecioFinal());
    }
    }

    if (ventascoleccionjuegosdigitales.isEmpty()) {
        System.out.println("No se han vendido juegos digitales :C");
    } else{
    System.out.println("JUEGOS DIGITALES VENDIDOS:");

    for (ProductoDigital producto : ventascoleccionjuegosdigitales) {
        System.out.println(producto.getNombre() + " - $" + producto.calcularPrecioFinal());
    }
}
    }


    static void venderProducto() {

        boolean VENDERSTOCK = true;

        while (VENDERSTOCK) {

            System.out.println("¿Que tipo de juego deseas comprar?");
            System.out.println("1. Juego Fisico");
            System.out.println("2. Juego Digital");
            System.out.println("3. Salir");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    venderjuegofisico();
                    break;

                case "2":
                    venderjuegodigital();
                    break;

                case "3":
                    VENDERSTOCK = false;
                    break;

                default:
                    System.out.println("Ingrese una opción válida");
                    break;
            }
        }
    }

    static void venderjuegofisico() {
        if (coleccionjuegosfisicos.isEmpty()) {
            System.out.println("No hay juegos fisicos registrados");
        } else {
            int contador = 0;
            for (ProductoFisico productoFisico : coleccionjuegosfisicos) {
                contador += 1;
                System.out.println(contador + ". " + productoFisico.getNombre() + ": Tiene un precio de $" + productoFisico.calcularPrecioFinal() + ". Y tiene un stock de: " + productoFisico.getStock());
            }
            System.out.println("¿Qué juego deseas comprar?");

            boolean TRY = false;

            while (!TRY) {
                try {
                    int Juego_a_comprar = Integer.parseInt(sc.nextLine());
                    Juego_a_comprar -= 1;
                    ProductoFisico producto = coleccionjuegosfisicos.get(Juego_a_comprar);

                    if (producto.getStock() > 0) {
                        producto.setStock(producto.getStock() - 1);
                        System.out.println("Compra realizada.");
                        ventascoleccionjuegosfisicos.add(producto);
                    } else {
                        System.out.println("No hay stock disponible.");
                    }
                    System.out.println("Desea realizar otra operacion?");
                    System.out.println("1. Sí");
                    System.out.println("2. No");

                    String otraOperacion = sc.nextLine();

                    if (otraOperacion.equals("2")) {
                        TRY = true;
                    } else if (!otraOperacion.equals("1")) {
                        System.out.println("Opción no válida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Tienes que ingresar solamente números");
                }

            }

        }
    }

    static void venderjuegodigital() {
        if (coleccionjuegosdigitales.isEmpty()) {
            System.out.println("No hay juegos digitales registrados");
        } else {
            int contador = 0;
            for (ProductoDigital productoFisico : coleccionjuegosdigitales) {
                contador += 1;
                System.out.println(contador + ". " + productoFisico.getNombre() + ": Tiene un precio de $" + productoFisico.calcularPrecioFinal() + ". Y tiene un stock de: " + productoFisico.getStock());
            }
            System.out.println("¿Qué juego deseas comprar?");

            boolean TRY = false;

            while (!TRY) {
                try {
                    int Juego_a_comprar = Integer.parseInt(sc.nextLine());
                    Juego_a_comprar -= 1;
                    ProductoDigital producto = coleccionjuegosdigitales.get(Juego_a_comprar);

                    if (producto.getStock() > 0) {
                        producto.setStock(producto.getStock() - 1);
                        System.out.println("Compra realizada.");
                        ventascoleccionjuegosdigitales.add(producto);
                    } else {
                        System.out.println("No hay stock disponible.");
                    }

                    System.out.println("Desea realizar otra operacion?");
                    System.out.println("1. Sí");
                    System.out.println("2. No");

                    String otraOperacion = sc.nextLine();

                    if (otraOperacion.equals("2")) {
                        TRY = true;
                    } else if (!otraOperacion.equals("1")) {
                        System.out.println("Opción no válida.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Tienes que ingresar solamente números");
                }

            }

        }
    }

    static void buscarProductoPorNombre() {

        System.out.println("Ingrese nombre del juego: ");

        String nombre_juego = sc.nextLine();

        for (ProductoFisico juego_fisico : coleccionjuegosfisicos) {

            if (juego_fisico.getNombre().contains(nombre_juego)) {

                System.out.println(juego_fisico.mostrarInfo());

            }

        }

        for (ProductoDigital juego_digital : coleccionjuegosdigitales) {

            if (juego_digital.getNombre().contains(nombre_juego)) {

                System.out.println(juego_digital.mostrarInfo());

            }

        }

    }

    static void listarProductos() {
        System.out.println("JUEGOS FISICOS: ");

        for (ProductoFisico productoF : coleccionjuegosfisicos) {
            System.out.println(productoF.mostrarInfo());
        }

        System.out.println("JUEGOS DIGITALES: ");

        for (ProductoDigital productoD : coleccionjuegosdigitales) {
            System.out.println(productoD.mostrarInfo());
        }
    }

    static void registrarProducto() {

        boolean mostrar_menu = true;

        while (mostrar_menu) {

            System.out.println("1. Registrar juego Fisico");

            System.out.println("2. Registrar juego Digital");

            System.out.println("3. Salir");

            System.out.println("Por favor ingrese su opción");

            String opcion_registrar_juego = sc.nextLine();

            switch (opcion_registrar_juego) {
                case "1":
                    registrarJuegoFisico();
                    break;

                case "2":
                    registrarJuegoDigital();
                    break;

                case "3":
                    mostrar_menu = false;
                    break;

                default:
                    System.out.println("Ingrese una opción válida");
                    break;
            }

        }
    }

    static void registrarJuegoFisico() {
// dato para mi, Al poner un ! es un tipo de negación//
        boolean registrado = false;

        while (!registrado) {

            try {
                System.out.println("Nombre del producto: ");
                String nombre = sc.nextLine();

                System.out.println("Precio base del producto: ");
                int precioBase = Integer.parseInt(sc.nextLine());

                System.out.println("Stock del producto: ");
                int stock = Integer.parseInt(sc.nextLine());

                System.out.println("Costo de envio: ");
                int costoEnvio = Integer.parseInt(sc.nextLine());

                coleccionjuegosfisicos.add(new ProductoFisico(nombre, precioBase, stock, costoEnvio));

                registrado = true;

                System.out.println("Juego registrado correctamentee C:");

            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar numeros validos.");
                System.out.println("Intenta nuevamente");
            }
        }
    }

    static void registrarJuegoDigital() {

        boolean registrado = false;

        while (!registrado) {
            try {
                System.out.println("Nombre del producto: ");

                String nombre = sc.nextLine();

                System.out.println("Precio base del producto: ");

                int precioBase = Integer.parseInt(sc.nextLine());

                System.out.println("Stock del producto: ");

                int Stock = Integer.parseInt(sc.nextLine());

                System.out.println("Descuento del producto: ");

                int Descuento = Integer.parseInt(sc.nextLine());

                System.out.println("Plataforma del producto: ");

                String Plataforma = sc.nextLine();

                coleccionjuegosdigitales.add(new ProductoDigital(nombre, precioBase, Stock, Descuento, Plataforma));

                registrado = true;

                System.out.println("Juego registrado correctamentee c:");

            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar numeros validos.");
                System.out.println("Intenta nuevamente");
            }
        }
    }

    static void precargarDatos() {
        System.err.println("*****************************");
        System.err.println("********CARGANDO DATOS*******");
        System.err.println("*****************************");

        coleccionjuegosdigitales.add(new ProductoDigital("Minecraft", 15000, 25, 15, "PC"));
        coleccionjuegosdigitales.add(new ProductoDigital("Terraria", 8000, 30, 10, "XBOX"));
        coleccionjuegosdigitales.add(new ProductoDigital("Hades", 12000, 18, 12, "PLAYSTATION"));
        coleccionjuegosdigitales.add(new ProductoDigital("Hollow Knight", 10000, 22, 8, "PC"));
        coleccionjuegosdigitales.add(new ProductoDigital("Elden Ring", 40000, 10, 20, "PLAYSTATION"));
        coleccionjuegosdigitales.add(new ProductoDigital("DOOM Eternal", 18000, 15, 14, "XBOX"));

        coleccionjuegosfisicos.add(new ProductoFisico("Red Dead Redemption 2", 35000, 12, 3000));
        coleccionjuegosfisicos.add(new ProductoFisico("God of War", 30000, 15, 2500));
        coleccionjuegosfisicos.add(new ProductoFisico("The Last of Us", 28000, 10, 2200));
        coleccionjuegosfisicos.add(new ProductoFisico("Mario Kart 8", 40000, 8, 3500));
        coleccionjuegosfisicos.add(new ProductoFisico("Resident Evil 4", 32000, 14, 2800));
        coleccionjuegosfisicos.add(new ProductoFisico("Spider-Man", 30000, 20, 2500));
        
    }

}
