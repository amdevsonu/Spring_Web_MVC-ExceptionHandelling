package com.sonuit.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice //to represent the class as a globalExceptionHandler
public class GlobalExceptionHandler {
	@ExceptionHandler(value=Exception.class)
	public ModelAndView handleException(Exception e) { 
		ModelAndView mav = new ModelAndView();
		mav.setViewName("errorPage");
		return mav;
	}
}
//(OR)
//if you want to direct send the response without any view page or presentation layer then use this bellow
//@RestControllerAdvice         //to represent the class as a globalExceptionHandler
//public class GlobalExceptionHandler {
//	@ExceptionHandler(value=Exception.class)
//	public String handleException(Exception e) { 
//		return "Some Error occurred please try after sometimes";
//	}
//}