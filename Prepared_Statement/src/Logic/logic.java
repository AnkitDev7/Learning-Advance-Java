package Logic;

import java.util.Scanner;

import Crud_Logic.crud;


public class logic {
	private static final int ADD_STUDENT = 1;
	private static final int  UPDATE_STUDENT = 2;
	private static final int VIEW_STUDENT = 3;
	private static final int VIEW_STUDENT_DETAILS = 4;
	private static final int DELETE_STUDENT = 5 ;
	private static final int EXIT = 6;
	
	private static final int MAX_ATTEMPT = 3;
	
	private crud crudOpreation;
	public logic() {
		crudOpreation = new crud();
	}
	

	public void dostart() {
		
		Scanner scanner = new Scanner(System.in);
		int attempt = 0 ;
		
       while (true) {
    		System.out.println("==========Student Management===========");
    		
    		System.out.println("Press -> 1  Add Student");
    		System.out.println("Press -> 2  Update Student");
    		System.out.println("Press -> 3  View Student");
    		System.out.println("Press -> 4  View Student Details");
    		System.out.println("Press -> 5   Delete Student");
    		System.out.println("Press -> 6   Exit");
    	    System.out.println("-----------------------------------------------------------");
    	    
    	    System.out.print("Enter Your Choice :- ");
    	    int Choice = 0;
    	    
    	    try {
				Choice = scanner.nextInt();
			   System.out.println("-----------------------------------------------------------");
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("Invalid input ! please Take a Number 1 to 5");
				
				attempt++;
				
				if (attempt >= MAX_ATTEMPT) {
					System.out.println("You Hava Reached the limit");
					scanner.close();
					return;
				}		
				continue;
			}
    	    
    	    if (Choice <  1 || Choice > 5  ) {
				System.out.println("Please take a value for 1 to 5 ");
				
				attempt++;				
				if (attempt >= MAX_ATTEMPT) {
					System.out.println("You Hava Reached the limit");
					scanner.close();
					return;
				}
				
			}
    	    
    	    switch (Choice) {
			case ADD_STUDENT:
				System.out.println("****************  Add Student ******************");
				break;
			
			case UPDATE_STUDENT:
				System.out.println("**************** Update Student*****************");
			    break;
			    
			case VIEW_STUDENT:
				System.out.println("******************View All  Student ******************");
				break;
				
			case VIEW_STUDENT_DETAILS:
				System.out.println("***************** View Student Details **************** ");
				break;
				
			case DELETE_STUDENT:
				System.out.println("****************** Delete Student ************8********");
				break;
				
			case EXIT:
				System.out.println("******************* Exit ******************************");
				System.out.println("Exit The student Management System");
				scanner.close();
				return;
			}
    	    
	}       
		    
	}
	
}
	

