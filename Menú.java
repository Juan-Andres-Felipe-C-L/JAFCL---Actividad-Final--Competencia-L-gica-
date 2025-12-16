import java.util.Scanner;

public class Menú {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorProductos registro = new GestorProductos();
        int opcion = 0;
        System.out.println("\n               GREEN  AND GREY PRODUCTS               ");
        System.out.println("                Sistema de la compañia               ");
        System.out.println("\n¡Bienvenido, usuario!");
        do {
            System.out.println("\nPor favor, lea con atención las siguientes opciones: ");
            System.out.println("1. Registrar productos.");
            System.out.println("2. Mostrar la información de todos los productos registrados.");
            System.out.println("3. Buscar un producto por su ID.");
            System.out.println("4. Actualizar información de un producto.");
            System.out.println("5. Eliminar un producto. ");
            System.out.println("6. Salir del programa.");
            System.out.print("Ingrese el número de la opción que quiere ejecutar ----> ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    int decision = 0;
                    boolean terminar = false;
                    while (!terminar) {
                        System.out.println("\nUsuario, ¿qué quiere ingresar: Un producto orgánico o uno tradicional?");
                        System.out.print("Escriba '1' para registrar uno orgánico, o '2' para uno tradicional: ");
                        decision = sc.nextInt();
                        while (decision != 1 && decision != 2) {
                            System.out.println("\nHA INGRESADO UNA OPCIÓN NO VALIDA.");
                            System.out.print("Por favor, ingrese '1' para registrar un producto orgánico, o '2' para registrar uno normal: ");
                            decision = sc.nextInt();
                        }
                        if (decision == 1) {
                            System.out.println("\nA continuación, ingrese la información del producto orgánico: ");
                            System.out.print("-Escriba el ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("-Escriba el nombre: ");
                            String nombre = sc.nextLine();
                            System.out.print("-Escriba el precio: $");
                            double precio = sc.nextDouble();
                            while (precio <= 0) {
                                System.out.println("\nVALOR DE PRECIO INVALIDO.");
                                System.out.print("Por favor, ingrese en números, un precio mayor a $0 COP: ");
                                precio = sc.nextDouble();
                            }
                            System.out.print("-Escriba la cantidad del producto en el Stock, en números: ");
                            int cantidad = sc.nextInt();
                            while (cantidad <= 0) {
                                System.out.println("\nDATO INVALIDO.");
                                System.out.print("Por favor, ingrese en un número mayor a 0 la cantidad del prodcuto en el stock: ");
                                cantidad = sc.nextInt();
                            }
                            System.out.println("-Escriba la calificación, en números, de calidad que han comentado los usuarios acerca del producto: ");
                            System.out.print("(1 = malo, 3 = regular , 5 = buen producto): ");
                            int calidad = sc.nextInt();
                            while (calidad != 1 && calidad != 3 && calidad != 5) {
                                System.out.println("\nDATO INVALIDO.");
                                System.out.print("Por favor, ingrese: '1' para malo, '2' para regular o '3' para buen producto: ");
                                calidad = sc.nextInt();
                            }
                            Productos productoOR = new ProductosOrganicos(id, nombre, precio, cantidad, calidad);
                            registro.setGestor(productoOR);
                            System.out.println("\nEL PRODCUTO HA SIDO REGISTRADO SASTIFACTORIAMENTE.");
                        } else if (decision == 2) {
                            System.out.println("\nA continuación, ingrese la información del producto NO orgánico: ");
                            System.out.print("-Escriba el ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("-Escriba el nombre: ");
                            String nombre = sc.nextLine();
                            System.out.print("-Escriba el precio: $");
                            double precio = sc.nextDouble();
                            while (precio <= 0) {
                                System.out.println("\nVALOR DE PRECIO INVALIDO.");
                                System.out.print("Por favor, ingrese en números, un precio mayor a $0 COP: ");
                                precio = sc.nextDouble();
                            }
                            System.out.print("-Escriba la cantidad del producto en el Stock, en números: ");
                            int cantidad = sc.nextInt();
                            while (cantidad <= 0) {
                                System.out.println("\nDATO INVALIDO.");
                                System.out.print("Por favor, ingrese en un número mayor a 0 la cantidad del prodcuto en el stock: ");
                                cantidad = sc.nextInt();
                            }
                            sc.nextLine();
                            System.out.print("-Escriba si el producto tiene químicos conservantes (escriba 'si' o 'no'): ");
                            String respuesta = sc.nextLine();
                            while (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no")) {
                                System.out.println("\nVALOR INGRESADO INVALIDO.");
                                System.out.print("Por favor, escriba 'si', si el producto tiene conservantes, o 'no' si no tiene: ");
                                respuesta = sc.nextLine();  
                            }
                            boolean conservantes = true;
                            if (respuesta.equalsIgnoreCase("si")) {
                                conservantes = true;
                            } else if (respuesta.equalsIgnoreCase("no")) {
                                conservantes = false;
                            }
                            Productos productoNoOR = new ProductosNoOrganicos(id, nombre, precio, cantidad, conservantes);
                            registro.setGestor(productoNoOR);                            
                            System.out.println("\nEL PRODCUTO HA SIDO REGISTRADO SASTIFACTORIAMENTE."); 
                        }
                        System.out.print("\nUsuario, ¿quiere hacer otro registro? Escriba '1' para sí, o '2' para no: ");
                        int seguir = sc.nextInt();
                        while (seguir != 1 && seguir != 2) {
                            System.out.println("\nOPCIÓN INVALIDA.");
                            System.out.print("Por favor, ingrese '1' para sí, o '2' para no: ");
                            seguir = sc.nextInt();
                        }
                        if (seguir == 1) {
                            terminar = false;
                        } else if (seguir == 2) {
                            terminar = true; 
                        }
                    }
                    break;
            
                case 2:
                    if (registro.getGestor().size() == 0) {
                        System.out.println("\n---> NO SE PUEDE HACER LA CONSULTA, NO HAY PRODUCTOS REGISTRADOS EN EL SISTEMA AÚN.");
                    } else {
                        System.out.println("\nLA INFORMACIÓN DE LOS PRODUCTOS ES LA SIGUIENTE:");
                        for (Productos producto : registro.getGestor()) {
                            System.out.println("\n-ID del producto: " + producto.getId() + ".");
                            System.out.println("-Nombre del producto: " + producto.getNombre() + ".");
                            System.out.println("-Precio del producto: $" + producto.getPrecio() + " COP.");
                            System.out.println("-Cantidad en Stock: " + producto.getCantidadEnStock() + ".");
                            System.out.println("-Característica del producto: " + producto.caracteristica());
                        }
                    }
                    break;

                case 3:
                    if (registro.getGestor().size() == 0) {
                        System.out.println("\n---> NO SE PUEDE HACER LA CONSULTA, NO HAY PRODUCTOS REGISTRADOS EN EL SISTEMA AÚN.");
                    } else {
                        System.out.println("\nUsuario, ¿qué producto desea consultar?");
                        System.out.print("Escriba el ID con el se identifica al producto: ");
                        int id = sc.nextInt();
                        registro.buscarProducto(id); 
                    }
                    break;

                case 4:
                    if (registro.getGestor().size() == 0) {
                        System.out.println("\n---> NO SE PUEDE HACER LA CONSULTA, NO HAY PRODUCTOS REGISTRADOS EN EL SISTEMA AÚN.");
                    } else {
                        System.out.println("\nUsuario, ¿qué producto desea actualizar?");
                        System.out.print("Escriba el ID con el se identifica al producto: ");
                        int id = sc.nextInt();
                        registro.actualizarProducto(id);; 
                    }
                    break;

                case 5:
                    if (registro.getGestor().size() == 0) {
                        System.out.println("\n---> NO SE PUEDE HACER LA CONSULTA, NO HAY PRODUCTOS REGISTRADOS EN EL SISTEMA AÚN.");
                    } else {
                        System.out.println("\nUsuario, ¿qué producto desea eliminar?");
                        System.out.print("Escriba el ID con el se identifica al producto: ");
                        sc.nextLine();
                        int id = sc.nextInt();
                        registro.eliminarProducto(id);
                    }
                    break;
            }
        } while (opcion != 6);
        sc.close();
        System.out.println("\n-----> HA SALIDO DEL PROGRAMA <-----");
    }
}