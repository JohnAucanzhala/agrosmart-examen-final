package ec.edu.espe.agrosmart.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductoFiltersTest {

    @Test
    void isValid_conPrecioMayorACeroYConCorreos_debeSerTrue() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);

        assertTrue(ProductoFilters.IS_VALID.test(producto));
    }

    @Test
    void isValid_conPrecioEnCero_debeSerFalse() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(4L, "Cacao en baba", "Cacao",
                BigDecimal.ZERO, correos);
        assertFalse(ProductoFilters.IS_VALID.test(producto));
    }

    @Test
    void isValid_conListaDeCorreosVacia_debeSerFalse() {
        Producto producto = new Producto(5L, "Cacao en polvo", "Cacao",
                new BigDecimal("65.00"), Collections.emptyList());

        assertFalse(ProductoFilters.IS_VALID.test(producto));
    }

    @Test
    void aMayusculas_alAplicarse_debeDevolverNuevaInstanciaConNombreEnMayusculas() {
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto original = new Producto(1L, "Cacao fino", "Cacao",
                new BigDecimal("120.50"), correos);
        Producto transformado = ProductoFilters.A_MAYUSCULAS.apply(original);
        assertTrue(transformado != original);
        assertTrue(transformado.getNombre().equals("CACAO FINO"));
        assertTrue(original.getNombre().equals("Cacao fino"));
    }
}