package com.sonuit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

//Handle Exception in spring web MVC using @GlobalExceptionHandler
@Controller
@ResponseBody
public class MessageController {
	@GetMapping("/Hello")
	public String getHelloMsg() {
		String msg="Hello User";
		int i=10/0;  //ArithmaticException
		return msg;
	}
	
	@GetMapping("/Bye")
	public String getByeMsg() {
		String msg="Bye User";
		return msg;
	}

}
