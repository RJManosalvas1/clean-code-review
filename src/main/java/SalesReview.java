import java.util.List;
import java.util.Locale;

/** Calcula y muestra el resumen de ventas aplicando las reglas de descuento. */
public class SalesReview {

    private static final int BULK_DISCOUNT_MIN_UNITS = 10;
    private static final double BULK_DISCOUNT_FACTOR = 0.90;
    private static final double VIP_DISCOUNT_FACTOR = 0.95;

    /**
     * Una línea de venta.
     *
     * @param name nombre del producto
     * @param price precio unitario
     * @param quantity unidades vendidas
     */
    public record Sale(String name, double price, int quantity) {

        /**
         * Calcula el total de la línea.
         *
         * @return precio unitario multiplicado por la cantidad
         */
        public double lineTotal() {
            return price * quantity;
        }
    }

    /**
     * Calcula el total final aplicando el descuento por volumen y el de cliente VIP.
     *
     * @param sales líneas de venta
     * @param isVip si el cliente es VIP
     * @return total con descuentos
     */
    public double calculateTotal(List<Sale> sales, boolean isVip) {
        return applyDiscounts(calculateSubtotal(sales), countUnits(sales), isVip);
    }

    /**
     * Imprime el detalle de ventas, el subtotal y el total final.
     *
     * @param sales líneas de venta
     * @param isVip si el cliente es VIP
     */
    public void printReport(List<Sale> sales, boolean isVip) {
        sales.forEach(sale -> System.out.println(sale.name() + ": " + sale.lineTotal()));

        double subtotal = calculateSubtotal(sales);
        double total = applyDiscounts(subtotal, countUnits(sales), isVip);

        System.out.printf(Locale.US, "Subtotal: %.2f%n", subtotal);
        System.out.printf(Locale.US, "Total: %.2f%n", total);
    }

    private double calculateSubtotal(List<Sale> sales) {
        double subtotal = 0;
        for (Sale sale : sales) {
            subtotal += sale.lineTotal();
        }
        return subtotal;
    }

    private int countUnits(List<Sale> sales) {
        int units = 0;
        for (Sale sale : sales) {
            units += sale.quantity();
        }
        return units;
    }

    private double applyDiscounts(double subtotal, int totalUnits, boolean isVip) {
        double amount = subtotal;
        if (totalUnits >= BULK_DISCOUNT_MIN_UNITS) {
            amount = amount * BULK_DISCOUNT_FACTOR;
        }
        if (isVip) {
            amount = amount * VIP_DISCOUNT_FACTOR;
        }
        return amount;
    }

    /**
     * Ejecuta un ejemplo del reporte.
     *
     * @param args no se utilizan
     */
    public static void main(String[] args) {
        SalesReview review = new SalesReview();

        List<Sale> sales = List.of(
                new Sale("Mouse", 20, 3),
                new Sale("Keyboard", 50, 7));

        review.printReport(sales, true);
    }
}
