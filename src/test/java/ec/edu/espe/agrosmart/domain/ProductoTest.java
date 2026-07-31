package ec.edu.espe.agrosmart.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void getters_conValoresDelConstructor_debeDevolverLosMismosValores() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);
        assertEquals(1L, producto.getId());
        assertEquals("Cacao fino", producto.getNombre());
        assertEquals("Cacao", producto.getCategoria());
        assertEquals(new BigDecimal("120.50"), producto.getPrecioUsd());
        assertEquals(1, producto.getCorreosNotificacion().size());
    }

    @Test
    void constructor_alMutarLaListaOriginalDespuesDeConstruir_noDebeAfectarAlProducto() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);

        correos.add("intruso@mail.com");

        assertEquals(1, producto.getCorreosNotificacion().size());
    }

    @Test
    void getCorreosNotificacion_alMutarLaListaOriginal_noDebeAfectarAlProducto() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);

        correos.add("intruso@mail.com");

        assertEquals(1, producto.getCorreosNotificacion().size());
        assertNotSame(correos, producto.getCorreosNotificacion());
    }

    @Test
    void getCorreosNotificacion_alIntentarModificarLaListaDevuelta_debeLanzarExcepcion() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);
        List<String> correosDevueltos = producto.getCorreosNotificacion();
        assertThrows(UnsupportedOperationException.class,
                () -> correosDevueltos.add("otro@mail.com"));
    }
}