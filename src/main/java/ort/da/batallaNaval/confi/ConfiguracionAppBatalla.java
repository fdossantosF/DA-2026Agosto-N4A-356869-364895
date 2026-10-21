package ort.da.batallaNaval.confi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ort.da.batallaNaval.modelos.Fachada;

@Configuration 
public class ConfiguracionAppBatalla {
    @Bean  
    public Fachada fachada(){

    return Fachada.getInstancia();
 }
}
