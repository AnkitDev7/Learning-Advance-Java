package tech.codeHunt.logic;

import java.util.Scanner;

import tech.codeHunt.crud.Crud;
import tech.codeHunt.dto.EmployeeDTO;

public class Logic {
	private final int INSERT_DATA = 1;
	private final int READ_DATA = 2;
	private final int UPDATE_DATA = 3;
	private final int DELETE_DATA = 4;
	private final int EXIT = 5;
	private static final int MAX_ATTEMPTS = 3;
	
	private String username;
	private String password;
	private String fullname;
	private String address;
	private int salary;
	
	private Crud crud ;
	public Logic() {
		crud = new Crud();
	}
	
	public void dostart() {
		
		Scanner scanner = new Scanner(System.in);
		int attempt = 0 ;

		while (true) {
			System.out.println("\n =============Menu Bar============");
			System.out.println("Press-1 : Insert Data");
			System.out.println("Press-2 : Read Data");
			System.out.println("Press-3 : Updata Data");
			System.out.println("Press-4 : Delete Data");
			System.out.println("Press-5 : Exit\n");
			System.out.println("-------------------------------------------------------");
			
			System.out.print("Enter Your Choice :- ");
			int choice = 0;
			
			try {
				choice = scanner.nextInt();
			} catch (Exception e) {
				System.out.println("Invalid Input ! please take a number 1 to 5 ");
				scanner.nextLine();
				
			   attempt ++;
			   if (attempt >=MAX_ATTEMPTS) {
				System.out.println("You hava reached the limit");
				scanner.close();
				return;
			}
				continue;
			}
			
			if (choice < 1 || choice  >  5) {
				System.out.println("Invalid Input ! please take a value 1 to 5 ");
				
				  attempt ++;
				   if (attempt >=MAX_ATTEMPTS) {
					System.out.println("You hava reached the limit");
					scanner.close();
					return;
				}
			}
			
			switch (choice) {
			case INSERT_DATA:
				System.out.println("============= Insert Data..... ==============");
				
				System.out.print("Enter your UserName :- ");
				username = scanner.next();
				
				System.out.print("Enter your Password :- ");
				 password = scanner.next();
				
				scanner.nextLine();
						
				System.out.print("Enter your FullName :- ");
				 fullname = scanner.nextLine();
				
				System.out.print("Enter your Address :- ");
				 address = scanner.nextLine();
				
				System.out.print("Enter your Salary :- ");
				salary = scanner.nextInt();
				
				EmployeeDTO employeeDTO = new EmployeeDTO(username, password, fullname, address, salary);
				
				crud.insert(employeeDTO);
				break;
			case READ_DATA:
				System.out.println("***************** Read Data.... *******************.");
				
				System.out.print("Enter Your UserName :- ");
				username = scanner.next();
				
				System.out.print("Enter Your Password :- ");
				password = scanner.next() ;
				
				crud.read(username , password);
				break;
			case UPDATE_DATA:
				System.out.println("*********************** Update Data.... ***********************");
				
				System.out.println("Enter Your UserName :- ");
				username = scanner.next();
				
				System.out.println("Enter your Salary :- ");
				 salary = scanner.nextInt();
				
				crud.update(username , salary);
				break;
			case DELETE_DATA:
				System.out.println("********************* Delete Data..... **********************");
				
				System.out.println("Enter Your UserName :- ");
				username = scanner.next();
				
				System.out.println("Enter Your salary :- ");
				 salary = scanner.nextInt();
				
				crud.delete(username , salary);
				break;
			case EXIT:
				System.out.println("Exit.....");
				scanner.close();
				return;
				
			}// Switch
		}// while
	
		
	} // dostart
}
