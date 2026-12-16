
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProducto {

    @Test
    void cifraUnaPalabra() {

        Producto p = new Producto("Hola", "A001", 25.0, 10);

        assertEquals("Hola", p.getNombre());
        assertEquals("A001", p.getCodigo());
        assertEquals(25.0, p.getPrecio(), 0.001);
        assertEquals(10, p.getStock());

    }

}
