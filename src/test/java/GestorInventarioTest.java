import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

    @Test
    void stockIgualCantidadSolicitada() {
        boolean resultado = gestor.hayStockSuficiente(20, 20);
        assertTrue(resultado);
    }

    @Test
    void numeroLoteNegativo() {
        assertEquals("ELECTRONICA-1", gestor.generarCodigoLote("electronica", -1));
    }

    @Test
    void numeroLoteMinimoNegativo() {
        assertEquals("ELECTRONICA-2147483648",
                gestor.generarCodigoLote("electronica", Integer.MIN_VALUE));
    }
}
