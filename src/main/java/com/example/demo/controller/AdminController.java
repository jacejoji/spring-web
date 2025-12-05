package com.example.demo.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.bean.DataBean;
import com.example.demo.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
AdminService adminService;
	@GetMapping("/welcome")
	public String m1()
	{
		return "<marquee scrollamount=50 behavior='alternate'><H1>Welcome to spring boot</h1></marquee>";
	}
@GetMapping("/data")
	public ArrayList<String> m2()
	{  	ArrayList<String> al=new ArrayList<>();
		al.add("Hello");
		al.add("World");
		return al;
	}
@GetMapping("/first")
public ModelAndView m3()
{
 return new ModelAndView("Login");
 }
@PostMapping("/submit")
public ModelAndView m4(@RequestParam("username")String user,@RequestParam("password")String pass)
{
	if(user.equals("admin")&&pass.equals("password"))
	{
		return new ModelAndView("Details");
	}
	else
		return new ModelAndView("Invalid");
}
@PostMapping("/data")
public String m5(@ModelAttribute("db")DataBean db)
{
	return "<center><h1>"+db.getName()+"<br>"+db.getAge()+"</center></h1>";
}
@PostMapping("/add")
public String m6(@ModelAttribute("db")DataBean db)
{
 int i= adminService.addData(db);
 return "<center><h1>"+i+"Record added successfully</center></h1>";

}
@GetMapping("/show")
public String m7()
{
	ArrayList<DataBean> al= adminService.showData();
	StringBuilder sb=new StringBuilder();
	sb.append("<center><h1>Details</h1>");
	sb.append("<table border=1 cellspacing=5 cellpadding=5 style='font-size:20'><tr><th>ID</th><th>Name</th><th>Age</th><th</tr>");
	for(DataBean db:al)
	{	
		sb.append("<tr><td>");
		sb.append(db.getId());
		sb.append("</td><td>");
		sb.append(db.getName());
		sb.append("</td><td>");
		sb.append(db.getAge());
	}
	sb.append("</center>");
	return sb.toString();
}
//Example
//@GetMapping("/selectAll")
//public ModelAndView meth8(Model m) {
//    ArrayList<FlightBean> allFlights = adserv.selectAllFlights();
//    System.out.println(allFlights);
//    m.addAttribute("aaa", allFlights);
//    return new ModelAndView("DisplayFlights");
//}

//@GetMapping("/display")
//public ModelAndView m8()
//{	
//	return new ModelAndView("Display","al",adminService.showData());
//	
//}
}
