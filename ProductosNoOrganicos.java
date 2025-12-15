public class ProductosNoOrganicos extends Productos {

    private boolean quimicosPreservan;

    public ProductosNoOrganicos() {

    }

    public ProductosNoOrganicos(int id, String nombre, double precio, int cantidadEnStock, boolean quimicosPreservan) {
        super(id, nombre, precio, cantidadEnStock);
        this.quimicosPreservan = quimicosPreservan;
    }

    public void setQuimicosPreservan(boolean quimicosPreservan) {
        this.quimicosPreservan = quimicosPreservan;
    }

    public boolean isQuimicosPreservan() {
        return quimicosPreservan;
    }

    @Override
    public String caracteristica() {        
        if (quimicosPreservan) {
            return "Este producto puede durar 2 años más, a partir de la fecha del lote al que pertenece.";      
        }else{
            return "Este producto puede durar 1 año más, a partir de la fecha del lote al que pertenece.";
        }
    }
    
}
