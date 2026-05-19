package com.btaindata.bankmanagement.serviceImpl;

import java.util.Scanner;

import com.btaindata.bankmanagement.model.Account;
import com.btaindata.bankmanagement.service.Rbi;

public class Sbi implements Rbi {

	Scanner sc=new Scanner(System.in);
	Account a=new Account();
	
	
	
	
	@Override
	public void createAccount() {
		// TODO Auto-generated method stub
		System.out.println("Enter account number");
		a.setAccNo(sc.nextInt(0));
		System.out.println("Enter name of Account Holder");
		a.setName(sc.next()+sc.nextLine());
		System.out.println("Emter MonNo of Account holder");
		a.setMobNo(sc.next()+sc.nextLine());
		System.out.println("Enter Adhar No of Account holder");
		a.setAdharNo(sc.next()+sc.nextLine());
		System.out.println("Enter gender of Account holder");
		a.setGender(sc.next()+sc.nextLine());
		System.out.println("Enter age of Account Holder");
		a.setAge(sc.nextInt(0));
		System.out.println("Chech balance");
		a.setBalance(sc.nextDouble());
		
		
	}

	@Override
	public void displayAllDetails() {
		// TODO Auto-generated method stub
		
		
		System.out.println(a.getAccNo());
		System.out.println(a.getName());
		System.out.println(a.getMobNo());
		System.out.println(a.getAdharNo());
		System.out.println(a.getGender());
		System.out.println(a.getAge());
		System.out.println(a.getBalance());
	}

	@Override
	public void dipositeMoney() {
		// TODO Auto-generated method stub
		double depValue=10000;
		a.setBalance(2000);
		a.setBalance(depValue+a.getBalance());
		
	}

	@Override
	public void withdrawl() {
		// TODO Auto-generated method stub
		
		double withdrawValue=9000;
		a.setBalance(a.getBalance() - withdrawValue);
	}

	@Override
	public void balanceCheck() {
		// TODO Auto-generated method stub
		
		double remBalance = a.getBalance();
		System.out.println(remBalance);
		
	}

}
