package com.codegnan.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgController {
	@GetMapping("/")
	public String getMessage() {
		return "hello user welcome to codegnan";
	}
}
