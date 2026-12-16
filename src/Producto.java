public class Producto {
    private String codigo;
    private String nombre;
    private Double precio;
    private int stock;

    // constructor
    public Producto(String nombre, String codigo, Double precio, int stock) {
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

    public Double getPrecio() {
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

    public boolean reponerUnidades(int cantidad) {
        if (cantidad >= 0 && cantidad < stock) {
            stock += cantidad;
            return true;
        } else {
            return false;
        }
    }

    public static void productoToString(String nombre, String codigo, int precio, int stock) {
        System.out.println("\nNombre: " + nombre + "\nCodigo: " + codigo + "\nPrecio: " + precio + "\nStock: " + stock);
    }

    public boolean venderUnidades(int cantidad) {
        if (cantidad <= stock && cantidad > 0) {
            stock -= cantidad;
            return true;
        } else {
            return false;
        }
    }

    public double aplicarDescuento(int descuento) {
        double discount = precio - (precio * (descuento / 100));
        return discount;
    }

    public boolean hayStock(int stock) {
        if (stock > 0) {
            return true;
        } else {
            return false;
        }
    }

    public double valorStock(int stock, double precio) {
        double valor = precio * stock;
        return valor;
    }
}
