import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.Test;

class SalesReviewTest {

    private final SalesReview review = new SalesReview();

    @Test
    void sinDescuentosDevuelveElSubtotal() {
        var sales = List.of(new SalesReview.Sale("Mouse", 20, 3));
        assertEquals(60.0, review.calculateTotal(sales, false), 0.0001);
    }

    @Test
    void conNueveUnidadesNoAplicaDescuentoPorVolumen() {
        var sales = List.of(new SalesReview.Sale("Cable", 11, 9));
        assertEquals(99.0, review.calculateTotal(sales, false), 0.0001);
    }

    @Test
    void conDiezUnidadesAplicaDescuentoDel10Porciento() {
        var sales = List.of(new SalesReview.Sale("Cable", 10, 10));
        assertEquals(90.0, review.calculateTotal(sales, false), 0.0001);
    }

    @Test
    void clienteVipAplicaCincoPorcientoAdicionalSobreElImporteDescontado() {
        var sales =
                List.of(
                        new SalesReview.Sale("Mouse", 20, 3),
                        new SalesReview.Sale("Keyboard", 50, 7));
        assertEquals(350.55, review.calculateTotal(sales, true), 0.0001);
    }

    @Test
    void clienteVipConMenosDeDiezUnidadesSoloRecibeDescuentoVip() {
        var sales = List.of(new SalesReview.Sale("Mouse", 20, 3));
        assertEquals(57.0, review.calculateTotal(sales, true), 0.0001);
    }

    @Test
    void listaVaciaDevuelveCero() {
        assertEquals(0.0, review.calculateTotal(List.of(), true), 0.0001);
    }

    @Test
    void reporteMuestraDetalleSubtotalYTotalEsperados() {
        var captured = new ByteArrayOutputStream();
        var original = System.out;
        System.setOut(new PrintStream(captured));
        try {
            SalesReview.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String expected =
                String.join(
                                System.lineSeparator(),
                                "Mouse: 60.0",
                                "Keyboard: 350.0",
                                "Subtotal: 410.00",
                                "Total: 350.55")
                        + System.lineSeparator();
        assertEquals(expected, captured.toString());
    }
}
