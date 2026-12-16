
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProducto {

    @Test
    void cifraUnaPalabra() {

        Producto p = new Producto(" ", "A001", -25, -10);

        assertEquals(" ", p.getNombre());
        assertEquals("A001", p.getCodigo());
        assertEquals(-25, p.getPrecio(), 0.001);
        assertEquals(-10, p.getStock());

    }

}
