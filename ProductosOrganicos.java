public class ProductosOrganicos extends Productos{

    private int calidadProducto;

    public ProductosOrganicos() {

    }

    public ProductosOrganicos(int id, String nombre, double precio, int cantidadEnStock, int calidadProducto) {
        super(calidadProducto, nombre, precio, cantidadEnStock);
        this.calidadProducto = calidadProducto;
    }

    public void setCalidadProducto(int calidadProducto) {
        this.calidadProducto = calidadProducto;
    }

    public int getCalidadProducto() {
        return calidadProducto;
    }

    @Override
    public String caracteristica() {
        String texto = "";
        switch (calidadProducto) {
            case 1:
                texto = "Los usuarios le dan 1 de calidad. Dicen que no lo recomiendan.";
                break;
        
            case 2:
                texto = "Los usuarios confiesan que el prodcuto es de 3 de calidad.";
                break;

            case 3:
                texto = "Los usuarios lo claifican con 5. Lo recomiendan.";
                break;
            
        }
        return texto;
    }
    
}
