package com.sonuit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DisplayController {
	@GetMapping("/Greet")
	@ResponseBody
	public String getGreetMsg() {
		String s=null;
		s.length();
		String msg="Hi Greet";
		return msg;
	}
}
