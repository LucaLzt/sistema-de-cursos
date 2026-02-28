package com.projects.courses_app;

import org.springframework.boot.SpringApplication;

public class TestCoursesAppApplication {

	public static void main(String[] args) {
		SpringApplication.from(CoursesAppApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
