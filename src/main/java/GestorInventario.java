/**
 * Aplica las reglas básicas de precios, disponibilidad y codificación de lotes
 * para las operaciones de inventario.
 *
 * @author Diego Ceron
 * @version 2.0
 */
public class GestorInventario {

    /**
     * Crea un gestor que aplica las reglas de negocio documentadas por esta clase.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio con descuento y, cuando corresponde, aplica un descuento
     * adicional para clientes frecuentes.
     *
     * @param precioBase precio original del producto
     * @param porcentajeDescuento porcentaje de descuento aplicado al precio base
     * @param esClienteFrecuente indica si se debe aplicar el 5 % adicional
     * @return precio final después de aplicar los descuentos
     * @throws IllegalArgumentException si el precio base o el porcentaje de descuento son negativos
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Determina si el inventario puede cubrir la cantidad solicitada. Tener
     * exactamente las unidades pedidas es suficiente para completar la solicitud.
     *
     * @param stockActual unidades disponibles; un valor negativo se considera inválido
     * @param cantidadSolicitada unidades requeridas; debe ser mayor que cero
     * @return {@code true} si hay unidades suficientes y los valores son válidos;
     *         {@code false} en caso contrario
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código de lote con la categoría normalizada y el valor absoluto
     * del número, evitando que un número negativo introduzca un separador extra.
     *
     * @param categoria nombre de la categoría; se recorta y convierte a mayúsculas
     * @param numero número del lote, normalizado a su magnitud positiva
     * @return código con formato {@code CATEGORIA-NUMERO}, o {@code null} si la
     *         categoría es nula o está en blanco
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        long numeroNormalizado = Math.abs((long) numero);
        return categoria.trim().toUpperCase() + "-" + numeroNormalizado;
    }
}
