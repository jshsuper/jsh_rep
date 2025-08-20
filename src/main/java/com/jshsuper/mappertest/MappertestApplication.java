package com.jshsuper.mappertest;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@Log4j2
@SpringBootApplication
@RequiredArgsConstructor
public class MappertestApplication {
	@Autowired
	private final userMpper um;

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(MappertestApplication.class, args);
		context.getBean(MappertestApplication.class).exe();
		System.out.println(context.getBean(userMpper.class).findAll());
		log.info(context.getDisplayName());
	}

	public void exe() {
		System.out.println("exe start.........");
		System.out.println(um.findById(1));
		System.out.println(um.findById(2));

	}
}
