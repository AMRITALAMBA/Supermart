package com.supermart.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

class ProductControllerTest {

	@Test
	void controllerClassIsPresentAndRegisteredWithSpringMvc() {
		assertNotNull(ProductController.class);
		assertTrue(AnnotatedElementUtils.hasAnnotation(ProductController.class, Controller.class),
				"ProductController should be annotated as a Spring MVC controller");
	}

	@Test
	void controllerDeclaresAtLeastOneRequestMappedMethod() {
		boolean hasMappedMethod = Arrays.stream(ProductController.class.getDeclaredMethods())
				.anyMatch(ProductControllerTest::hasRequestMapping);

		assertTrue(hasMappedMethod, "ProductController should expose at least one request-mapped method");
	}

	private static boolean hasRequestMapping(Method method) {
		return Arrays.stream(method.getAnnotations())
				.anyMatch(annotation -> AnnotatedElementUtils.hasAnnotation(annotation.annotationType(), RequestMapping.class));
	}
}
