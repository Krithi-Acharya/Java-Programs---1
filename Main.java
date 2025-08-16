package program1;

public class Main {
	public static void main(String args[]) {
		
		// Creating Employee1 object from Employee class
		Employee employee1=new Employee("Krithi",109,700);
		
		// Creating Employee2 object from Employee class
		Employee employee2=new Employee("Suhana",66,700); 
		
		// Showing the current details of Employee1
		employee1.Details();		
		// Increasing salary of Employee1 and displaying the modified salary
		employee1.increase_salary(20);
		
		// Print a blank line
		System.out.println("");

		// Showing the current details of Employee2
		employee2.Details();
		// Increasing salary of Employee2 and displaying the modified salary
		employee2.increase_salary(20);		
	}
}
