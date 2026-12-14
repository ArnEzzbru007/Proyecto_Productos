import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int opcion = 0;
        while (opcion < 0) {
            System.out.println(
                    "1. Listar productos\r\n" + //
                            "2. Añadir producto\r\n" + //
                            "3. Vender unidades\r\n" + //
                            "4. Reponer stock\r\n" + //
                            "5. Aplicar descuento\r\n" + //
                            "6. Valor total del inventario\r\n" + //
                            "0. Salir");
            opcion = read.nextInt();

            switch (opcion) {
                case 1:

                    System.out.println("Nombre");
                    String nombre = read.nextLine();
                    System.out.println("Codigo");
                    String codigo = read.nextLine();
                    System.out.println("Precio");
                    int precio = read.nextInt();
                    System.out.println("Stock");
                    int stock = read.nextInt();

                    Producto product = new Producto(nombre, codigo, precio, stock);
                    product.productoToString(nombre, codigo, precio, stock);
                    break;

                case 2:

                    System.out.println("Cantidad que se quiere añadir");
                    int cantidad = read.nextInt();
                    System.out.println("Codigo de producto a añadir");
                    int codigo2 = read.nextInt();
                    System.out.println("Nombre de el producto");
                    String nombre2 = read.nextLine();

                    p
                    break;
            }
        }

        read.close();
    }
}
