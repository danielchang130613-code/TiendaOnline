import java.util.ArrayList;
import java.util.List;

public class Categoría {
    private String nombre;
    private String descripcion;
    private List<Producto> productos;

    public Categoría(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.productos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public void agregarProducto(Producto producto){
        productos.add(producto);
    }
    public void eliminarProducto(String codigo) {
        productos.removeIf(p -> p.getId().equals(codigo));
    }

    public Producto buscarProducto(String codigo) {
        for(Producto p : productos) {
            if(p.getId().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public double getValorTotalProductos() {
        double total = 0;
        for(Producto p : productos) {
            total += p.getValorInventario();
        }
        return total;
    }

}
