package com.example;

import com.example.entity.client;
import com.example.service.ClientService;
import com.example.service.ClientServiceImpl;

public class Test {
	public static void main(String args[]) {
		ClientService cs = new ClientServiceImpl();
		if (cs.addclient(new client("koyel", "bjp", "b@gmailc.om"))) {
			System.out.println("add");
		} else {
			System.out.println("not add");
		}
	}
}
