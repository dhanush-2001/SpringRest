package com.exl.controller;


import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class WishMessageController {
	
	@GetMapping("/wish")
	public ResponseEntity<String> showMessage(){
		LocalDateTime ldt=LocalDateTime.now();
		int hour = ldt.getHour();
		String msg=null;
		if(hour <12)
			msg="Hi GoodMorning";
		else if (hour <16)
			msg="Hi Good Afternoon";
		else if (hour <20)
			msg="Good Evening";
		else
			msg="Good Night";
		ResponseEntity<String> entity = new ResponseEntity<String>(msg,HttpStatus.OK);
		return entity;
	}

}
