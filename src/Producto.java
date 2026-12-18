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

    public boolean setPrecio(Double precio) {
        if (precio > 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean reponerUnidades(int cantidad) {
<<<<<<< HEAD
        if (cantidad >= 0) {
=======
        if (cantidad > 0) {
>>>>>>> 261d7dd3b84ef6afe1bcac251f757db524147a4e
            stock += cantidad;
            return true;
        } else {
            return false;
        }
    }

    public boolean venderUnidades(int cantidad) {
        if (cantidad <= stock && cantidad > 0) {
            stock -= cantidad;
            return true;
        } else {
            return false;
        }
    }

    public boolean aplicarDescuento(int descuento) {
        if (descuento >= 0 && descuento <= 100) {
            double discount = precio - (precio * (descuento / 100.0));
            this.precio = discount;
            return true;
        }
        return false;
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
