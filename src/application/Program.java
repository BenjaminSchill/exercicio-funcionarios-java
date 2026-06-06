package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Employee> list = new ArrayList<>();
		
		System.out.print("Enter the number of employees: ");
		int N = sc.nextInt(); 
		
		for (int i = 1; i <= N; i++) { 
			System.out.println("Employee #" + i + " data: ");
			System.out.print("Outsourced (y/n)? ");
			char resp = sc.next().toLowerCase().charAt(0); 
			sc.nextLine();
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Hours: ");
			Integer hours = sc.nextInt(); 
			System.out.print("Value per hour: ");
			Double valuePerHour = sc.nextDouble(); 
			
			if (resp == 'y') { 
				System.out.print("Additional charge: ");
				Double additionalCharge = sc.nextDouble();
				
				OutsourcedEmployee outEmp = new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge);
				list.add(outEmp); 
			}
			else if (resp == 'n') { 
				Employee emp = new Employee(name, hours, valuePerHour); 
				list.add(emp);
			}
		}
		System.out.println();
		
		for (Employee emp : list) { 
			System.out.println(emp);
		}
		
		
		
		sc.close();
	}
}
