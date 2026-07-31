package ec.edu.espe.agrosmart;

import ec.edu.espe.agrosmart.entity.ProductoEntity;
import ec.edu.espe.agrosmart.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class AgrosmartApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgrosmartApplication.class, args);
	}
	@Bean
	CommandLineRunner sembrarProductos(ProductoRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				ProductoEntity p1 = new ProductoEntity();
				p1.setNombreProducto("Cacao fino de aroma Arriba");
				p1.setPrecioUsd(new BigDecimal("145.50"));
				p1.setStockKg(500);
				p1.setCategoria("Cacao");
				p1.setCorreosNotificacion("ventas@agrosmart.ec");

				ProductoEntity p2 = new ProductoEntity();
				p2.setNombreProducto("Cacao organico en grano");
				p2.setPrecioUsd(new BigDecimal("210.00"));
				p2.setStockKg(320);
				p2.setCategoria("Cacao");
				p2.setCorreosNotificacion("exportaciones@agrosmart.ec,calidad@agrosmart.ec");

				ProductoEntity p3 = new ProductoEntity();
				p3.setNombreProducto("Cacao CCN-51 tostado");
				p3.setPrecioUsd(new BigDecimal("98.75"));
				p3.setStockKg(410);
				p3.setCategoria("Cacao");
				p3.setCorreosNotificacion("comercial@agrosmart.ec");

				// precio en 0
				ProductoEntity p4 = new ProductoEntity();
				p4.setNombreProducto("Cacao en baba fermentado");
				p4.setPrecioUsd(BigDecimal.ZERO);
				p4.setStockKg(150);
				p4.setCategoria("Cacao");
				p4.setCorreosNotificacion("soporte@agrosmart.ec");

				// sin correos
				ProductoEntity p5 = new ProductoEntity();
				p5.setNombreProducto("Cacao en polvo natural");
				p5.setPrecioUsd(new BigDecimal("65.00"));
				p5.setStockKg(200);
				p5.setCategoria("Cacao");
				p5.setCorreosNotificacion("");

				repository.save(p1);
				repository.save(p2);
				repository.save(p3);
				repository.save(p4);
				repository.save(p5);
			}
		};
	}
}