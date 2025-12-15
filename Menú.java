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
                    
                    break;
            
                case 2:
                    
                    break;

                case 3:
                    
                    break;

                case 4:
                    
                    break;

                case 5:
                    
                    break;
            }
        } while (opcion != 6);
        sc.close();
        System.out.println("\n-----> HA SALIDO DEL PROGRAMA <-----");
    }
}