
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProducto {

    @Test
    void cifraUnaPalabra() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertEquals("Alejandro Aaron", prueba.getNombre());
        assertEquals("A001", prueba.getCodigo());
        assertEquals(25.0, prueba.getPrecio());
        assertEquals(10, prueba.getStock());
    }

    @Test
    void vender() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertTrue(prueba.venderUnidades(5));
        assertTrue(prueba.venderUnidades(5));
        assertFalse(prueba.venderUnidades(20));
        assertFalse(prueba.venderUnidades(0));
        assertFalse(prueba.venderUnidades(-10));

    }

    @Test
    void reponer() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertTrue(prueba.reponerUnidades(10));
        assertTrue(prueba.reponerUnidades(0));
        assertFalse(prueba.reponerUnidades(-10));

    }

    @Test
    void setPrecio() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertTrue(prueba.setPrecio(2.0));
        assertFalse(prueba.setPrecio(0.0));
        assertFalse(prueba.setPrecio(-15.0));
    }

    @Test
    void aplicarDescuento() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertTrue(prueba.aplicarDescuento(25));
        assertEquals(15.0, prueba.getPrecio());

        Producto prueba2 = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertTrue(prueba2.aplicarDescuento(0));
        assertEquals(20.0, prueba2.getPrecio());

        Producto prueba3 = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertTrue(prueba3.aplicarDescuento(100));
        assertEquals(0.0, prueba3.getPrecio());
    }

    @Test
    void hayStock() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertTrue(prueba.hayStock(1));
        Producto prueba2 = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertFalse(prueba2.hayStock(0));
    }

    @Test
    void calcularValorStock() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertEquals(200.0, prueba.valorStock(10, 20.0));
    }
}
