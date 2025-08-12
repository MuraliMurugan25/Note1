package com.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class NotesController {
	@GetMapping(value = "/Note1")
	public String getMethodName() {
		return "Hello World";
	}
	

}
