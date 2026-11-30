import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class GestorInventarioTest {
    
    private final GestorInventario gestor = new GestorInventario();

    @Test
    void precioBaseNegativo() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(-100, 10, true));
    }

    @Test
    void descuentoNegativo() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(100, -10, false));
    }

}
