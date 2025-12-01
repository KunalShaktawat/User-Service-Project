package com.consoleBased;

import java.util.ArrayList;
import java.util.List;

public class UserServices {
	private List<User> users=new ArrayList<>();
	
	public String registered(String userName,String password, String email) {
		for(User u:users) {
			if(u.getName().equalsIgnoreCase(userName)) {
				return "Invalid name";
			}
		}
		
		users.add(new User(userName,password,email));
		return "Registration Successful";
		
	}
	
	public String login(String userName,String password) {
		for(User u:users) {
			if(u.getName().equalsIgnoreCase(userName) && u.getPassword().equals(password)) {
				return "Login Successful--"+u.getName();
			}
		}
		return "Invalid username or password";
		
	}
	
	public void show() {
		System.out.println("-----Registered users are-----");
		for(User u:users) {
			System.out.println("Username :"+u.getName()+" | Password :"+u.getPassword());
		}
	}
	
        
}
