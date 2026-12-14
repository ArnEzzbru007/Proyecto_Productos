public class Producto {
    private String codigo;
    private String nombre;
    private int precio;
    private int stock;

    // constructor
    public Producto(String nombre, String codigo, int precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // setter

    public boolean setPrecio(int precio) {
        if (precio >= 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void productoToString(String nombre, String codigo, int precio, int stock) {
        System.out.println("\nNombre: " + nombre + "\nCodigo: " + codigo + "\nPrecio: " + precio + "\nStock: " + stock);
    }

    // public static int listadoProductos(int cantidad, int stock) {
    // if (cantidad >= 0) {

    // }
    // }

}
