
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProducto {

    @Test
    void cifraUnaPalabra() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertEquals("Alejandro Aaron", prueba.getNombre());
        assertEquals("A001", prueba.getCodigo());
        assertEquals(25.0, prueba.getPrecio(), 0.001);
        assertEquals(10, prueba.getStock());
    }

    @Test
    void vender() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 25.0, 10);
        assertTrue(prueba.venderUnidades(5));
        assertTrue(prueba.venderUnidades(10));
        assertFalse(prueba.venderUnidades(20));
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
        assertTrue(prueba.setPrecio(22.0));
        assertFalse(prueba.setPrecio(0.0));
        assertFalse(prueba.setPrecio(-15.0));
    }

    @Test
    void aplicarDescuento() {
        Producto prueba = new Producto("Alejandro Aaron", "A001", 20.0, 10);
        assertEquals(15.0, prueba.aplicarDescuento(25));

    }

}
