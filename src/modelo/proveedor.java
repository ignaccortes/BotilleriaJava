package modelo;

/**
 *
 * @author Ignacio
 */
public class proveedor {
    
    private int idProveedor;
    private String nombreProveedor, fonoProveedor, direccionProveedor;

    public proveedor() {
    }

    public proveedor(int idProveedor, String nombreProveedor, String fonoProveedor, String direccionProveedor) {
        this.idProveedor = idProveedor;
        this.nombreProveedor = nombreProveedor;
        this.fonoProveedor = fonoProveedor;
        this.direccionProveedor = direccionProveedor;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public String getFonoProveedor() {
        return fonoProveedor;
    }

    public void setFonoProveedor(String fonoProveedor) {
        this.fonoProveedor = fonoProveedor;
    }

    public String getDireccionProveedor() {
        return direccionProveedor;
    }

    public void setDireccionProveedor(String direccionProveedor) {
        this.direccionProveedor = direccionProveedor;
    }
    
    
}
