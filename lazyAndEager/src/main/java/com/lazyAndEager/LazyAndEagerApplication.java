package com.lazyAndEager;

import com.lazyAndEager.controller.EagerLoader;
import com.lazyAndEager.controller.LazyLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LazyAndEagerApplication {

	public static void main(String[] args) {
	ApplicationContext applicationContext=SpringApplication.run(LazyAndEagerApplication.class, args);

		applicationContext.getBean(EagerLoader.class);
//		System.out.println(lazyLoader);
	}

}
