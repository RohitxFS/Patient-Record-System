package com.hibernate.Patient_Record_System;

import java.util.Scanner;

import Repository.PatientRepo;
import entity.Patient;

public class Menu {
	
	public void showMenu() {

		Scanner sc = new Scanner(System.in);
		PatientRepo repo = new PatientRepo();
		
		System.out.println("=============");
		System.out.println("---WELCOME TO PATIENT RECORD SYSTEM---");
		System.out.println("=============");
		
		int choice = 0;
		
		do {
			System.out.println("Select Option ::: ");
			System.out.println("1. Add New Patient : ");
			System.out.println("2. View All Records : ");
			System.out.println("3. Update Disease : ");
			System.out.println("4. Delete Patient By ID : ");
			System.out.println("5. Exit");
			System.out.print("Enter Choice ::>> ");
			
			choice = sc.nextInt();
			sc.nextLine();  
			
			switch(choice) {
			
			
//			Add new patient
			case 1:
				System.out.println("PROVIDE THE FOLLOWING INFORMATION");
				
				System.out.println("Enter The Name : ");
				String name = sc.nextLine();
				
				System.out.println("Enter the Age : ");
				int age = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter the Disease : ");
				String disease = sc.nextLine();
				
				System.out.println("Enter the Admitted Date : ");
				String admittedDate = sc.nextLine();
				
				Patient p = new Patient();
				p.setName(name);
				p.setAge(age);
				p.setDisease(disease);
				p.setAdmittedDate(admittedDate);
				
				repo.addPatient(p);
				System.out.println("Patient Added Successfully ... ");
				break;
				
//				View All Records
			case 2:
				System.out.println("View All Records");
				repo.viewPatients();
				break;
				
//				Update disease 
			case 3:
				System.out.println("Enter the ID : ");
				int id = sc.nextInt();
				sc.nextLine();
				
				System.out.println("New disease : ");
				String disease1 = sc.nextLine();
				
				repo.updateDisease(id, disease1);
				break;
				
//				Delete patient by ID 
			case 4:
				System.out.println("Enter the Patient ID to delete : ");
				int idd = sc.nextInt();
				
				repo.deletePatient(idd);
				System.out.println("Patient Info Delete Successfully");
				break;
				
			case 5:
				System.out.println("Are you sure (yes/no): ");
				String yes = sc.nextLine();
				
				// ========= IF + ELSE (your requirement) =========
				if (yes.equalsIgnoreCase("yes")) {
					System.out.println("Application Closed :) ");
					sc.close();
					return;      // exit program
				} else {
					System.out.println("Exit Cancelled...");
				}
				break;
				// =================================================
				
			default:
				System.out.println("Invalid Option... plz choose 1-5 ");
			
			} // switch end
			
		} while(true);
	}
}
