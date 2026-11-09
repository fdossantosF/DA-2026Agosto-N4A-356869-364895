package ort.da.batallaNaval;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ort.da.batallaNaval.modelos.DatosPrueba;

@SpringBootApplication
public class BatallaNavalApplication {

	public static void main(String[] args) {
		DatosPrueba.cargarDatos();
		SpringApplication.run(BatallaNavalApplication.class, args);
	}

}
