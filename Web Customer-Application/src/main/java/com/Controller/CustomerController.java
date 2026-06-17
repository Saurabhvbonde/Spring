package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.ast.Indexer;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.DBA.ImplCustomerDBA;
import com.Modal.Customer;

@Controller
public class CustomerController {

	@Autowired
	private ImplCustomerDBA db;

	@RequestMapping
	public String start() {
		    return "Login";
	}

	
	@RequestMapping("/login")
    public String loginCheck(@RequestParam("em") String em, @RequestParam("ps") String ps) {

		if (db.login(em, ps))
		return "index";
		return "Login";
	}

	@RequestMapping("/register")
	public String registerCustomer() {
		return "CustomerRegister";
		}
	
	@RequestMapping("/save")
	public String insertCustomer(@RequestParam("cid") int cid,@RequestParam("cnm") String cnm,@RequestParam("cad") String cad,@RequestParam("cph") String cph,@RequestParam("cem") String cem,@RequestParam("cps") String cps) {
		Customer cu = new Customer();
		
		cu.setCid(cid);
		cu.setCname(cnm);
		cu.setAddress(cad);
		cu.setContact(cps);
		cu.setEmail(cem);
		cu.setPassword(cps);
		db.addNewCustomer(cu);
		return "index";
	}
	
	@RequestMapping("/update")
	public String updateCustomer() {
		return "CustomerUpdate";
	}
	
	@RequestMapping("/customerUpdate")
	public String CustomerUpdate(@RequestParam("cid") int cid,@RequestParam("cph") String cph) {
//		Customer cu = new Customer();
//		
//		cu.setCid(cid);
//		cu.setContact(cph);
		
		db.updateCustomer(cph, cid);
		return "index";
	}
	
	@RequestMapping("/delete")
	public String deleteCustomer() {
		return "CustomerDelete";
	}
}
