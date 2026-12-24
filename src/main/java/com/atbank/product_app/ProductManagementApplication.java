package com.atbank.product_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.atbank.product_app.model.repository")
@EnableElasticsearchRepositories(basePackages = "com.atbank.product_app.model.search")
@SpringBootApplication
@PropertySource("classpath:application-${spring.profiles.active:default}.properties")
public class ProductManagementApplication
{

	public static void main(String[] args) {
		SpringApplication.run(ProductManagementApplication.class, args);
	}

}
