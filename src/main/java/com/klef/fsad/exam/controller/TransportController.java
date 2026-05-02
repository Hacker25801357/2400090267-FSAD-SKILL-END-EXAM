package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportManager;

@RestController
@RequestMapping("/transport")
public class TransportController {
	@Autowired
	TransportManager TM;
	@PostMapping("/save")
	public String insertData(@RequestBody Transport T) {
		String ack = TM.addTransport(T);
		return ack;
	}
	@DeleteMapping("/delete/{tid}")
	public String deleteData(@PathVariable Long tid) {
		String ack = TM.deleteTransport(tid);
		return ack;
	}
}
