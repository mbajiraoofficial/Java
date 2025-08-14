package com.sample.MVCDemo.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

	@RequestMapping(value="/greet",method = RequestMethod.GET)
	@ResponseBody
	public String Greet()
	{
		return "Hey User! Thanks for call!";
	}
	
	@RequestMapping(value = "/test")
	public String ShowTest()
	{
		return "sample";
	}
	
	@RequestMapping(value = "/dashboard",method = RequestMethod.GET)
	public String showDashboard(Model model)
	{
		model.addAttribute("message","This is from Controller");
		model.addAttribute("date",LocalDateTime.now());
		return "dashboard";
	}
}
