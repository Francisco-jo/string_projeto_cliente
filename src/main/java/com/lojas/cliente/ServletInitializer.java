package com.lojas.cliente;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(ClienteApplication.class);
	}

}

// Essa classe serve para permitir que o projeto Spring Boot rode dentro de um servidor web
// externo (como Apache Tomcat, JBoss ou WildFly)
// caso for empacotar o sistema em um arquivo .war em vez de executá-lo de forma independente (.jar).