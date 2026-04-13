package com.example.entity;

public class client {
	private String name;
	private String address;
	private String email;

	/**
	 * @param name
	 * @param description
	 * @param email
	 */

	public client(String name, String address, String email) {
		super();
		this.name = name;
		this.address = address;
		this.email = email;
	}

	/**
	 * 
	 */
	client() {
		// TODO Auto-generated constructor stub
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
