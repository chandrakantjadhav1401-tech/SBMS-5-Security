package com.chanduandjava.Rest;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {
	 
//	EVERYONE -without Login
	 @GetMapping("/welcome")
	 public String welcome()
	 {
		 return "welcome i am chandu";
		 
	 }
	 
//	 Admin
	 @GetMapping("/admin")
	 public String admin()
	 {
		 return "welcome admin";
	 }
	 
//	 User access
	 @GetMapping("/user")
	 public String  user()
	 {
		 return "Hello User";
	 }
	 
	 @GetMapping("/contact")
	 public String contact()
	 {
		 return "+91998836282";
	 }

}
