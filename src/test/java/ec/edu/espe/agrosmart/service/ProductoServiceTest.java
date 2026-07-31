package ec.edu.espe.agrosmart.service;

import ec.edu.espe.agrosmart.domain.Producto;
import ec.edu.espe.agrosmart.entity.ProductoEntity;
import ec.edu.espe.agrosmart.exception.ProductoNoEncontradoException;
import ec.edu.espe.agrosmart.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class ProductoServiceTest {

    private ProductoEntity crearEntidad(Long id, String nombre, BigDecimal precio, String correos) {
        ProductoEntity entity = new ProductoEntity();
        entity.setIdProducto(id);
        entity.setNombreProducto(nombre);
        entity.setPrecioUsd(precio);
        entity.setStockKg(100);
        entity.setCategoria("Cacao");
        entity.setCorreosNotificacion(correos);
        return entity;
    }

    private List<ProductoEntity> datosDePrueba() {
        List<ProductoEntity> lista = new ArrayList<>();
        lista.add(crearEntidad(1L, "Cacao fino de aroma Arriba",
                new BigDecimal("145.50"), "ventas@agrosmart.ec"));
        lista.add(crearEntidad(2L, "Cacao organico en grano",
                new BigDecimal("210.00"), "exportaciones@agrosmart.ec"));
        lista.add(crearEntidad(3L, "Cacao CCN-51 tostado",
                new BigDecimal("98.75"), "comercial@agrosmart.ec"));
        lista.add(crearEntidad(4L, "Cacao en baba fermentado",
                BigDecimal.ZERO, "soporte@agrosmart.ec"));
        lista.add(crearEntidad(5L, "Cacao en polvo natural",
                new BigDecimal("65.00"), ""));
        return lista;
    }

    @Test
    void obtenerProductosComercializables_conTresValidosYDosInvalidos_debeEmitirSoloLosValidos() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        Mockito.when(repo.findAll()).thenReturn(datosDePrueba());
        ProductoService service = new ProductoService(repo, null);
        Flux<Producto> flujo = service.obtenerProductosComercializables();
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    void obtenerProductosComercializables_conTodosInvalidos_debeEmitirSoloElGenerico() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        List<ProductoEntity> soloInvalidos = new ArrayList<>();
        soloInvalidos.add(crearEntidad(4L, "Cacao en baba fermentado",
                BigDecimal.ZERO, "soporte@agrosmart.ec"));
        soloInvalidos.add(crearEntidad(5L, "Cacao en polvo natural",
                new BigDecimal("65.00"), ""));
        Mockito.when(repo.findAll()).thenReturn(soloInvalidos);
        ProductoService service = new ProductoService(repo, null);
        Flux<Producto> flujo = service.obtenerProductosComercializables();
        StepVerifier.create(flujo)
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    void buscarPorId_conIdInexistente_debeTerminarEnError() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        Mockito.when(repo.findById(9999L)).thenReturn(Optional.empty());
        ProductoService service = new ProductoService(repo, null);
        StepVerifier.create(service.buscarPorId(9999L))
                .expectError(ProductoNoEncontradoException.class)
                .verify();
    }
}