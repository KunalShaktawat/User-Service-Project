package com.consoleBased;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		UserServices service=new UserServices();
		while(true){
			System.out.println("-----MENU-----");
			System.out.println("1.Registration\n2.Login\n3.Display Users\n4.Exit");
			System.out.println("Enter choice");
			int choice=sc.nextInt();
			sc.nextLine();
			switch(choice){
			   case 1:
				   System.out.println("Enter the name");
				   String userName=sc.nextLine();
				   
				   System.out.println("Enter the password");
				   String password=sc.nextLine();
				   
				   System.out.println("Enter the email");
				   String email=sc.nextLine();
				   
				   String register=service.registered(userName,password,email);
				   System.out.println(register);
				   break;
				   
			   case 2:
				   System.out.println("Enter the username");
				   String userna=sc.nextLine();
				   
				   System.out.println("Enter the password");
				   String pass=sc.nextLine();
				   
				   System.out.println(service.login(userna,pass));
				   break;
				   
			   case 3:
				   service.show();
				   break;
				   
			   case 4:
				   System.out.println("-----Exit-----");
				   sc.close();
				   System.exit(0);
				   
			   default:
				   System.out.println("Wrong choice try again");
				   
			}
		}
	}

	

}
