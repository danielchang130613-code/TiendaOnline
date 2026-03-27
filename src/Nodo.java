import java.util.ArrayList;
import java.util.List;


public class Nodo <E>{
    private E info;
    private  List<Nodo<E>> hijos;

    public Nodo(E info) {
        this.info = info;
        this.hijos = new ArrayList<>();
    }

    public E getInfo() {
        return info;
    }

    public void setInfo(E info) {
        this.info = info;
    }

    public List<Nodo<E>> getHijos() {
        return hijos;
    }

    public void setHijos(List<Nodo<E>> hijos) {
        this.hijos = hijos;
    }

    public boolean esHoja(){
        return hijos.isEmpty();
    }

    public int obtenerGrado(){
        return hijos.size();
    }

    public void agregarHijo(E datoHijo){
        hijos.add(new Nodo<>(datoHijo));
    }

    public void agregarHijo(Nodo<E> hijo){
        hijos.add(hijo);
    }
}
