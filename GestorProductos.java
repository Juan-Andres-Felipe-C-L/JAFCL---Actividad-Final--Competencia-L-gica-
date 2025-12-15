import java.util.ArrayList;

public class GestorProductos {
    
    private ArrayList<Productos> registro;
    
    public GestorProductos() {
        this.registro = new ArrayList<>();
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
            if (registro.get(acumulador).getId() == id) {
                System.out.println("\nDATOS DEL PRODUCTO:");
                System.out.println("-El ID del producto: " + registro.get(acumulador).getId() + ".");
                System.out.println("-Nombre del producto: " + registro.get(acumulador).getNombre() + ".");
                System.out.println("-Precio: $" + registro.get(acumulador).getPrecio() + " COP.");
                System.out.println("-Cantidad en Stock: " + registro.get(acumulador).getCantidadEnStock() + ".");
                System.out.println("-Característica: " + registro.get(acumulador).caracteristica() + ".");
                valor = true;
            } else if (acumulador == registro.size()) {
                System.out.println("\nNO SE ENCONTRÓ UN PRODUCTO QUE TUVIERÁ EL NÚMERO DEL ID DIGITADO.");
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
            if (registro.get(acumulador).getId() == id) {
                System.out.println("\nDATOS DEL PRODUCTO:");
                System.out.println("-El ID del producto: " + registro.get(acumulador).getId() + ".");
                System.out.println("-Nombre del producto: " + registro.get(acumulador).getNombre() + ".");
                System.out.println("-Precio: $" + registro.get(acumulador).getPrecio() + " COP.");
                System.out.println("-Cantidad en Stock: " + registro.get(acumulador).getCantidadEnStock() + ".");
                System.out.println("-Característica: " + registro.get(acumulador).caracteristica() + ".");
                valor = true;
            } else if (acumulador == registro.size()) {
                System.out.println("\nNO SE ENCONTRÓ UN PRODUCTO QUE TUVIERÁ EL NÚMERO DEL ID DIGITADO.");
                valor = true;
            } else {
                acumulador++;
            }
        } while (!valor);    
    }
}
