import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int opcion = 1;
        int cantidad = 50;
        Producto[] listaProductoTienda = new Producto[cantidad];
        int contador = 0;
        String code = "";
        boolean codigoValido = false;
        while (opcion > 0) {
            System.out.println("\n-----------MENU-----------");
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
                            System.out.println("\n----------INFORMACION----------");
                            System.out.println("\nNombre del producto: " + producto.getNombre());
                            System.out.println("Codigo del producto: " + producto.getCodigo());
                            System.out.println("Precio del producto: " + producto.getPrecio());
                            System.out.println("Unidades en Stock del producto: " + producto.getStock());
                        }
                    }
                    break;

                case 2:
                    System.out.println("Nombre");
                    String nombre = read.nextLine();
                    System.out.println("Codigo");
                    String codigo = read.nextLine();

                    if (contador > 0) {
                        for (int i = 0; i < listaProductoTienda.length; i++) {
                            while (listaProductoTienda[i] != null
                                    && listaProductoTienda[i].getCodigo().equals(codigo)) {
                                System.out.println("ERROR NO PUEDES TENER EL MISMO CODIGO");
                                codigo = read.nextLine();
                            }
                        }
                    }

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
                    System.out.println("Dame el codigo de el producto");
                    code = read.nextLine();
                    System.out.println("Dame la cantidad de Unidades a vender");
                    cantidad = read.nextInt();
                    read.nextLine();

                    boolean productoVendido = false;

                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            listaProductoTienda[i].venderUnidades(cantidad);
                            productoVendido = true;
                            if (listaProductoTienda[i].getStock() == 1) {
                                System.out.println(
                                        "Te queda solo : " + listaProductoTienda[i].getStock()
                                                + " unidad de tu producto");
                            } else {
                                System.out.println(
                                        "Te quedan: " + listaProductoTienda[i].getStock() + " unidades de tu producto");
                            }
                            break;
                        }
                    }
                    if (productoVendido == false) {
                        System.out.println("ERROR");
                    }
                    break;

                case 4:
                    System.out.println("Dame el codigo de producto");
                    code = read.nextLine();
                    System.out.println("Cantidad que quieres reponer");
                    cantidad = read.nextInt();

                    codigoValido = false;
                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            listaProductoTienda[i].reponerUnidades(cantidad);
                            System.out.println(
                                    "Ahora tienes: " + listaProductoTienda[i].getStock() + " productos en tu tienda");
                            codigoValido = true;
                            break;
                        } else {
                            codigoValido = false;
                        }
                    }
                    break;

                case 5:

                    System.out.println("Dame el codigo del producto");
                    code = read.nextLine();
                    System.out.println("Introduce el % de descuento");
                    int descuento = read.nextInt();
                    codigoValido = false;
                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            listaProductoTienda[i].aplicarDescuento(descuento);
                            System.out.println("Ahora tu producto vale: "
                                    + listaProductoTienda[i].getPrecio() + " euros");
                            codigoValido = true;
                            break;
                        } else {
                            codigoValido = false;
                        }
                    }
                    if (codigoValido = false) {
                        System.out.println("ERROR");
                    }
                    break;

                case 6:
                    System.out.println("Dame el codigo del producto");
                    code = read.nextLine();
                    codigoValido = false;

                    for (int i = 0; i < listaProductoTienda.length; i++) {
                        if (listaProductoTienda[i] != null && listaProductoTienda[i].getCodigo().equals(code)) {
                            precio = listaProductoTienda[i].getPrecio();
                            stock = listaProductoTienda[i].getStock();
                            System.out.println(listaProductoTienda[i].valorStock(stock, precio));
                            codigoValido = true;
                            break;
                        } else {
                            codigoValido = false;
                        }
                    }
                    if (codigoValido == false) {
                        System.out.println("Error");
                    }
                    break;
            }
        }
        read.close();
    }
}