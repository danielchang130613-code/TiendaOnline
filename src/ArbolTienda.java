import java.util.*;
import java.util.List;

public class ArbolTienda {
    private Nodo<Categoría> raiz;

    public ArbolTienda() {
        this.raiz = null;
    }

    public void aggRaíz(Categoría categoría){
        if(raiz == null){
            raiz = new Nodo<>(categoría);
        }
    }

    public boolean aggSubCategoria(String nombrePadre, Categoría subcategoria){
        if (raiz == null){
            System.out.println("Error: No hay raíz en el árbol");
            return false;
        }
        Nodo<Categoría> padre = buscarCategoría(nombrePadre);
        if(padre != null){
            if(buscarCategoría(subcategoria.getNombre()) == null){
                padre.agregarHijo(subcategoria);
                return true;
            } else {
                System.out.println("La categoría " + subcategoria.getNombre() + " ya existe");
                return false;
            }
        }
        System.out.println("No se encontró la categoría padre " + nombrePadre);
        return false;
    }

    public boolean agregarProductoACategoria(String nombreCategoría, Producto producto){
        Nodo<Categoría> nodoCategoría = buscarCategoría(nombreCategoría);
        if(nodoCategoría != null){
            nodoCategoría.getInfo().agregarProducto(producto);
            System.out.println("✓ Producto '" + producto.getNombre() + "' agregado a " + nombreCategoría);
            return true;
        }
        System.out.println("No se encontró la categoría: " + nombreCategoría);
        return false;
    }

    private Nodo<Categoría> buscarCategoría(String nombre){
        return buscarNodoRecursivo(raiz, nombre.trim());
    }

    private Nodo<Categoría> buscarNodoRecursivo(Nodo<Categoría> nodo, String nombre){
        if(nodo == null){
            return null;
        }

        if(nodo.getInfo().getNombre().trim().equalsIgnoreCase(nombre)){
            return nodo;
        }

        for(Nodo<Categoría> hijo : nodo.getHijos()){
            Nodo<Categoría> encontrado = buscarNodoRecursivo(hijo, nombre);
            if(encontrado != null)
                return encontrado;
        }
        return null;
    }

    public Producto buscarProducto(String codigo){
        return buscarProductoRecursivo(raiz, codigo);
    }

    private Producto buscarProductoRecursivo(Nodo<Categoría> nodo, String codigo){
        if (nodo == null){
            return null;
        }
        Producto encontrado = nodo.getInfo().buscarProducto(codigo);
        if (encontrado != null){
            return encontrado;
        }
        for(Nodo<Categoría> hijo : nodo.getHijos()){
            encontrado = buscarProductoRecursivo(hijo, codigo);
            if(encontrado != null){
                return encontrado;
            }
        }
        return null;
    }

    public List<Nodo<Categoría>> recorridoDFS(){
        List<Nodo<Categoría>> resultado = new ArrayList<>();
        if (raiz == null){
            return resultado;
        }
        Deque<Nodo<Categoría>> pila = new ArrayDeque<>();
        pila.push(raiz);

        while(!pila.isEmpty()){
            Nodo<Categoría> actual = pila.pop();
            resultado.add(actual);

            List<Nodo<Categoría>> hijos = actual.getHijos();
            if (hijos != null && !hijos.isEmpty()) {
                // Agregar hijos en orden inverso para mantener el orden DFS
                for (int i = hijos.size() - 1; i >= 0; i--) {
                    pila.push(hijos.get(i));
                }
            }
        }
        return resultado;
    }

    public boolean eliminarCategoria(String nombre) {
        if(raiz == null) return false;

        if(raiz.getInfo().getNombre().equalsIgnoreCase(nombre)) {
            raiz = null;
            return true;
        }
        return eliminarCategoriaRecursivo(raiz, nombre);
    }

    private boolean eliminarCategoriaRecursivo(Nodo<Categoría> nodo, String nombre) {
        List<Nodo<Categoría>> hijos = nodo.getHijos();

        for(int i = 0; i < hijos.size(); i++) {
            if(hijos.get(i).getInfo().getNombre().equalsIgnoreCase(nombre)) {
                hijos.remove(i);
                return true;
            }
        }

        for(Nodo<Categoría> hijo : hijos) {
            if(eliminarCategoriaRecursivo(hijo, nombre)) {
                return true;
            }
        }
        return false;
    }

    public int contarCategorias() {
        return recorridoDFS().size();
    }

    public int contarProductosTotales() {
        List<Nodo<Categoría>> categorias = recorridoDFS();
        int total = 0;
        for (Nodo<Categoría> nodo : categorias) {
            total += nodo.getInfo().getProductos().size();
        }
        return total;
    }

    public double calcularValorTotalInventario() {
        List<Nodo<Categoría>> categorias = recorridoDFS();
        double total = 0;
        for (Nodo<Categoría> nodo : categorias) {
            total += nodo.getInfo().getValorTotalProductos();
        }
        return total;
    }
}