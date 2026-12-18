package com.supermart.controller;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

class CategoryControllerTest {

	@Test
	void categoryControllerDeclaresPublicEndpointMethods() {
		boolean hasPublicEndpoint = Arrays.stream(CategoryController.class.getDeclaredMethods())
				.filter(method -> Modifier.isPublic(method.getModifiers()))
				.anyMatch(CategoryControllerTest::hasRequestMapping);

		assertTrue(hasPublicEndpoint,
				"CategoryController should declare at least one public request-mapped endpoint");
	}

	@Test
	void requestMappedMethodsArePublic() {
		assertTrue(Arrays.stream(CategoryController.class.getDeclaredMethods())
				.filter(CategoryControllerTest::hasRequestMapping)
				.allMatch(method -> Modifier.isPublic(method.getModifiers())),
				"CategoryController request-mapped methods should be public");
	}

	private static boolean hasRequestMapping(Method method) {
		return Arrays.stream(method.getDeclaredAnnotations())
				.map(annotation -> annotation.annotationType().getSimpleName())
				.anyMatch(name -> name.equals("RequestMapping") || name.equals("GetMapping")
						|| name.equals("PostMapping") || name.equals("PutMapping")
						|| name.equals("PatchMapping") || name.equals("DeleteMapping"));
	}
}
