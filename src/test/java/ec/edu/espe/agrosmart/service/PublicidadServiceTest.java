package ec.edu.espe.agrosmart.service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;

class PublicidadServiceTest {

    @Test
    void generarPublicidad_conRespuestaExitosaDelProveedor_debeEmitirElTextoTalCual() {
        AgroSmartAIService ia = Mockito.mock(AgroSmartAIService.class);
        Mockito.when(ia.generarPublicidad(any(), any()))
                .thenReturn("Cacao fino de aroma, calidad premium para exportacion.");
        ProductoService service = new ProductoService(null, ia);
        StepVerifier.create(service.generarPublicidad("Cacao fino de aroma", "exportadores europeos"))
                .expectNext("Cacao fino de aroma, calidad premium para exportacion.")
                .verifyComplete();
    }

    @Test
    void generarPublicidad_cuandoElProveedorFalla_debeEmitirMensajeDeRespaldo() {
        AgroSmartAIService ia = Mockito.mock(AgroSmartAIService.class);
        Mockito.when(ia.generarPublicidad(any(), any()))
                .thenThrow(new RuntimeException("429 Too Many Requests"));
        ProductoService service = new ProductoService(null, ia);
        StepVerifier.create(service.generarPublicidad("Cacao", "exportadores"))
                .expectNextMatches(texto -> texto.contains("no disponible"))
                .verifyComplete();
    }
}