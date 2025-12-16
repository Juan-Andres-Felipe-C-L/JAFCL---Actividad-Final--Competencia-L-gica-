import java.util.ArrayList;
import java.util.Scanner;

public class GestorProductos {
    
    private ArrayList<Productos> registro;
    private Scanner sc;
    
    public GestorProductos() {
        this.registro = new ArrayList<>();
        this.sc = new Scanner(System.in);
    }

    public void setGestor(Productos producto) {
        registro.add(producto);
    }

    public ArrayList<Productos> getGestor() {
        return registro;
    }

    public void buscarProducto(int id) {
        int acumulador = 0;
        boolean valor = false;
        do {
            if (acumulador == registro.size()) {
                System.out.println("\nNO SE ENCONTRÓ UN PRODUCTO QUE TUVIERA EL NÚMERO DEL ID DIGITADO.");
                valor = true;            
            } else if (registro.get(acumulador).getId() == id) {
                System.out.println("\nDATOS DEL PRODUCTO:");
                System.out.println("-El ID del producto: " + registro.get(acumulador).getId() + ".");
                System.out.println("-Nombre del producto: " + registro.get(acumulador).getNombre() + ".");
                System.out.println("-Precio: $" + registro.get(acumulador).getPrecio() + " COP.");
                System.out.println("-Cantidad en Stock: " + registro.get(acumulador).getCantidadEnStock() + ".");
                System.out.println("-Característica: " + registro.get(acumulador).caracteristica() + ".");
                valor = true;
            } else {
                acumulador++;
            }
        } while (!valor);
    }

    public void actualizarProducto(int id) {
        int acumulador = 0;
        boolean valor = false;
        do {
            if (acumulador == registro.size()) {
                System.out.println("\nNO SE ENCONTRÓ UN PRODUCTO QUE TUVIERÁ EL NÚMERO DEL ID DIGITADO.");
                valor = true;
            } else if (registro.get(acumulador).getId() == id) {
                System.out.println("\nDATOS ACTUALES DEL PRODUCTO:");
                System.out.println("-El ID del producto: " + registro.get(acumulador).getId() + ".");
                System.out.println("-Nombre del producto: " + registro.get(acumulador).getNombre() + ".");
                System.out.println("-Precio: $" + registro.get(acumulador).getPrecio() + " COP.");
                System.out.println("\nUsuario, por favor, ingrese los nuevos datos referentes al producto actual: ");
                System.out.print("-Nuevo nombre: ");
                String nombre = sc.nextLine();
                registro.get(acumulador).setNombre(nombre);
                System.out.print("-Precio nuevo: $");
                double precio = sc.nextDouble();
                while (precio <= 0) {
                    System.out.println("\nVALOR DE PRECIO INVALIDO.");
                    System.out.print("Por favor, ingrese en números, un precio mayor a $0 COP: ");
                    precio = sc.nextDouble();
                }
                registro.get(acumulador).setPrecio(precio);
                System.out.print("-Actualización de cantidad en Stock (por favor ingresar números): ");
                int cantidad = sc.nextInt();
                while (cantidad <= 0) {
                    System.out.println("\nDATO INVALIDO.");
                    System.out.print("Por favor, ingrese en un número mayor a 0 la cantidad del prodcuto en el stock: ");
                    cantidad = sc.nextInt();
                }
                registro.get(acumulador).setCantidadEnStock(cantidad);
                System.out.println("\nSE HA REALIZADO EL CAMBIO EFECTIVAMENTE.");
                valor = true;

            } else {
                acumulador++;
            }
        } while (!valor);    
    }

    public void eliminarProducto(int id) {
        int acumulador = 0;
        boolean valor = false;
        do {
            if (acumulador == registro.size()) {
                System.out.println("\nNO SE ENCONTRÓ UN PRODUCTO CON EL ID INGRESADO.");
                valor = true;              
            } else if (registro.get(acumulador).getId() == id) {
                System.out.println("\nDATOS DEL PRODUCTO QUE SE QUIERE ELIMINAR:");
                System.out.println("-El ID del producto: " + registro.get(acumulador).getId() + ".");
                System.out.println("-Nombre del producto: " + registro.get(acumulador).getNombre() + ".");
                System.out.print("\nUsuario, ¿está seguro de que quiere eleiminar este producto? (Escriba 'si' o 'no'): ");
                String decision = sc.nextLine();
                while (!decision.equalsIgnoreCase("si") && !decision.equalsIgnoreCase("no")) {
                    System.out.println("\nHA INGRESADO UNA OPCIÓN INVALIDA.");
                    System.out.print("Por favor, escriba 'si' para continuar con el proceso de eliminar, o 'no' para cancelarlo: ");
                    decision = sc.nextLine();
                }
                if (decision.equalsIgnoreCase("si")) {
                    registro.remove(acumulador);
                    System.out.println("\nSE HA ELIMINADO EL PRODCUTO EFECTIVAMENTE.");
                    valor = true;
                } else if (decision.equalsIgnoreCase("no")) {
                    System.out.println("\nSE HA CANCELADO LA ELIMINACIÍON.");
                    valor = true;
                }
            } else {
                acumulador++;
            }
        } while (!valor);    
    }
}