import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int opcion = 1;
        int cantidad = 50;
        Producto[] listaProductoTienda = new Producto[cantidad];
        int contador = 0;
        String code = "";
        while (opcion > 0) {
            System.out.println(
                    "\n1. Listar productos\r\n" + //
                            "2. Añadir producto\r\n" + //
                            "3. Vender unidades\r\n" + //
                            "4. Reponer stock\r\n" + //
                            "5. Aplicar descuento\r\n" + //
                            "6. Valor total del inventario\r\n" + //
                            "0. Salir");
            opcion = read.nextInt();
            read.nextLine();

            switch (opcion) {
                case 1:
                    for (Producto producto : listaProductoTienda) {
                        if (producto != null) {
                            System.out.println("\nNombre del producto: " + producto.getNombre());
                            System.out.println("\nCodigo del producto: " + producto.getCodigo());
                            System.out.println("\nPrecio del producto: " + producto.getPrecio());
                            System.out.println("\nUnidades en Stock del producto: " + producto.getStock());
                        }
                    }
                    break;

                case 2:
                    System.out.println("Nombre");
                    String nombre = read.nextLine();
                    System.out.println("Codigo");
                    String codigo = read.nextLine();
                    System.out.println("Precio");
                    Double precio = read.nextDouble();
                    read.nextLine();
                    System.out.println("Stock");
                    int stock = read.nextInt();
                    read.nextLine();

                    listaProductoTienda[contador] = new Producto(nombre, codigo, precio, stock);
                    contador++;
                    break;

                case 3:
                    System.out.println("Dame la cantidad de Unidades a vender");
                    cantidad = read.nextInt();
                    read.nextLine();
                    System.out.println("Dame el codigo de el producto");
                    code = read.nextLine();

                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            listaProductoTienda[i].venderUnidades(cantidad);
                            System.out.println(listaProductoTienda[i].getStock());
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("Dame el codigo de producto");
                    code = read.nextLine();
                    System.out.println("Cantidad que quieres reponer");
                    cantidad = read.nextInt();

                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            listaProductoTienda[i].reponerUnidades(cantidad);
                            System.out.println(listaProductoTienda[i].getStock());
                            break;
                        }
                    }
                    break;

                case 5:

                    System.out.println("Dame el codigo del producto");
                    code = read.nextLine();
                    System.out.println("Introduce el % de descuento");
                    int descuento = read.nextInt();

                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            System.out.println(listaProductoTienda[i].aplicarDescuento(descuento));
                            break;
                        }
                    }
                    break;

                case 6:
                    System.out.println("Dame el codigo del producto");
                    code = read.nextLine();
                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i].getCodigo().equals(code)) {
                            precio = listaProductoTienda[i].getPrecio();
                            stock = listaProductoTienda[i].getStock();
                            System.out.println(listaProductoTienda[i].valorStock(stock, precio));
                            break;
                        }
                    }
                    break;
            }
        }
        read.close();
    }
}