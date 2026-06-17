package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class CustomerController {
	@Autowired
	//private ImplCustomerDBA db;

	@RequestMapping
	public String start() {
		    return "Start";
	}
}
