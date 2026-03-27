import java.util.List;

public class Main {
    public static void main(String[] args) {

        ArbolTienda tienda = new ArbolTienda();
        System.out.println("<<<<Tienda Online>>>>");

               // Creacion de la Raiz del Arbol
        Categoría laTienda = new Categoría("La Tienda", "Raiz del  Arbol");
        tienda.aggRaíz(laTienda);
        System.out.println("Raiz Creada :La Tienda");

        //Categorias Principales de la Tienda Online
        Categoría electronica = new Categoría("Electrónica", "Dispositivos Electónicos");
        Categoría ropa = new Categoría("Ropa", "Prendas de Vestir");
        Categoría hogar = new Categoría("Hogar", "Artiulos para el Hogar");

        tienda.aggSubCategoria("La Tienda", electronica);
        tienda.aggSubCategoria("La Tienda", ropa);
        tienda.aggSubCategoria("La Tienda", hogar);
        System.out.println("<<<<Categorías Principales Agregadas Exitosamente>>>>");


        //SubCategorías de Electrónica
        Categoría computadoras = new Categoría ("Computadoras", "Equipos de Computo");
        Categoría celulares = new Categoría("Celulares", "Telefonos Moviles");
        Categoría audio = new Categoría ("Audio", "Audifonos y Bocinas");

        tienda.aggSubCategoria("Electrónica", computadoras);
        tienda.aggSubCategoria("Electrónica", celulares);
        tienda.aggSubCategoria("Electrónica", audio);

        //SubCategoria de Computadoras
        Categoría laptops = new Categoría("Laptops", "Computadoras Portátiles");
        Categoría pc = new Categoría("PC", "Computadoras de Escritorio");

        tienda.aggSubCategoria("Computadoras", laptops);
        tienda.aggSubCategoria("Computadoras", pc);

        //SubCategoria de Celulares
        Categoría android = new Categoría("Android" , "Telefonos Android");
        Categoría iOS = new Categoría("iOS" , "Telefonos Iphone");

        tienda.aggSubCategoria("Celulares", android);
        tienda.aggSubCategoria("Celulares", iOS);

        //SubCategoría de Audio
        Categoría audifonos = new Categoría("Audifonos", "Audifonos y Headset");
        Categoría bocinas = new Categoría("Bocinas", "Bocinas y Parlantes");

        tienda.aggSubCategoria("Audio", audifonos);
        tienda.aggSubCategoria("Audio", bocinas);

        //SubCategoría de Ropa
        Categoría hombre = new Categoría("Hombre", "Ropa para caballero");
        Categoría mujer = new Categoría("Mujer", "Ropa para dama");

        tienda.aggSubCategoria("Ropa", hombre);
        tienda.aggSubCategoria("Ropa", mujer);

        //SubCategoria de Hombre
        Categoría camisa = new Categoría("Camisa", "Camisas Formales ");
        Categoría zapatos = new Categoría("Zapatos", "Zapatos para Caballero");

        tienda.aggSubCategoria("Hombre", camisa);
        tienda.aggSubCategoria("Hombre", zapatos);

        //SubCategoria de Mujer
        Categoría vestido = new Categoría("Vestido", "Vestidos de Todo Tipo");
        Categoría blusas = new Categoría("Blusas", "Blusas para Damas");

        tienda.aggSubCategoria("Mujer", vestido);
        tienda.aggSubCategoria("Mujer", blusas);

        // SubCategoría de Hogar
        Categoría sala = new Categoría("Sala", "Muebles para la Sala");
        Categoría cocina = new Categoría("Cocina", "Utensulios de Cocina");

        tienda.aggSubCategoria("Hogar",sala);
        tienda.aggSubCategoria("Hogar" ,cocina);

        System.out.println("Estructura Jerárquica Completada");


        //Insercion de Productos
        tienda.agregarProductoACategoria("Laptops", new Producto("Lenovo ThinkPad", "859", 130.00, 12));
        tienda.agregarProductoACategoria("Laptops", new Producto("MacBook Pro 14", "236", 125.50, 15));
        tienda.agregarProductoACategoria("PC", new Producto("HP Desktop", "P001", 650.00, 5));
        tienda.agregarProductoACategoria("PC", new Producto("Dell Optiplex", "P002", 720.00, 6));

        tienda.agregarProductoACategoria("iOS", new Producto("iPhone 15 Pro", "009", 456.00, 25));
        tienda.agregarProductoACategoria("Android", new Producto("Samsung Galaxy S24", "005", 299.99, 30));
        tienda.agregarProductoACategoria("Android", new Producto("Xiaomi", "105", 200.00,10));

        tienda.agregarProductoACategoria("Bocinas", new Producto("Sony WH-1000XM5", "087", 349.00, 40));
        tienda.agregarProductoACategoria("Audifonos", new Producto("AirPods Pro", "196", 249.00, 35));

        tienda.agregarProductoACategoria("Camisa", new Producto("Polo Clasica", "003", 25.00, 44));
        tienda.agregarProductoACategoria("Zapatos", new Producto("Nike Air Force", "055", 105.00, 22));

        tienda.agregarProductoACategoria("Blusas", new Producto("Top", "122", 21, 23));

        tienda.agregarProductoACategoria("Cocina", new Producto("Juego de sartenes", "217", 129.99, 3));
        tienda .agregarProductoACategoria("Sala", new Producto("Mesa de Centro", "099", 499.00, 58));


        System.out.println("\n RECORRIDO DFS");
        List<Nodo<Categoría>> recorrido = tienda.recorridoDFS();

        System.out.println("Orden de recorrido de categorías:");
        int contador = 1;
        for (Nodo<Categoría> nodo : recorrido) {
            Categoría cat = nodo.getInfo();
            System.out.println(contador + ". " + cat.getNombre());
            contador++;
        }

        System.out.println("Buscando productos...");
        System.out.println();

        Producto prod1 = tienda.buscarProducto("859");
        if (prod1 != null) {
            System.out.println("Producto encontrado: " + prod1.getNombre() + " - $" + prod1.getPrecio());
        } else {
            System.out.println("Producto no encontrado");
        }

        Producto prod2 = tienda.buscarProducto("217");
        if (prod2 != null) {
            System.out.println("Producto encontrado: " + prod2.getNombre() + " - $" + prod2.getPrecio());
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println("Eliminando categoria 'Blusas'...");
        boolean eliminado = tienda.eliminarCategoria("Blusas");
        if (eliminado) {
            System.out.println("Categoria 'Blusas' eliminada correctamente");
        } else {
            System.out.println("No se pudo eliminar la categoria");
        }


        System.out.println("Estadisticas Actuales de la Tienda Online:");
        System.out.println("Total de Categorías :" + tienda.contarCategorias());
        System.out.println("Total de Productos Actuales:" + tienda.contarProductosTotales());
        System.out.println("Valor Actual del Inventario:" + tienda.calcularValorTotalInventario());


    }
}