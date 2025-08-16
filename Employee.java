package program1;

public class Employee {
	// Defining Attributes
	String name;
	int id;
	double salary;
	
	// Building the constructor for the class
	Employee(String n,int id,long sal){
		this.name=n;
		this.id=id;
		this.salary=sal;            	
	}
	
	// Function to display details of the Employee 
	void Details() {
		System.out.println("Employee ID:"+ id);
		System.out.println("Name:"+name);
		System.out.println("Salary:"+salary);     
	}
	
	// Function to increase the salary by taking the percentage as input and display the modified salary
	void increase_salary(double percentage) {
		salary=salary+(salary*percentage)/100;
		System.out.println(name +"'s salary is increased by" +" "+ salary );
	}               
} 	
