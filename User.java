package oct11;
//Write to demonstrate the use of single level inheritance in the following
//application
//In Software company , every employee has basic details such as name,employeeId,
//and Salary.A Manager is also an employee but has additional responsibilities 
// such as managing a department and approving leaves of the team members.
//Write a java program to implement this scenario using single level inheritance,
//where:
//   - The Employee class stores general employee details and methods.
//   - the Manager class inherits from the Employee class and adds extra functionality
//     specific to managers.

// Employee:
/*      -name,employeeId,Salary
 *       -Parameterized constructor to initialize the data members
 *       -displayDetails() to display employee information
 *       -work() to print"Employee working on assigned task".
 *       
 *  Manager:
 *   -department
 *   -Parameterized constructor to initialize all fields(use super call)
 *   -approveLeave(String employeeName)
 *   -DisplayManagerDetails() to display details of the manager
 *    */
 class Employee {
	int empId;
	String name;
	double salary;
	Employee(int empId,String name,double salary){
		this.empId=empId;
		this.name=name;
		this.salary=salary;
	}
	public void displayDetails() {
		System.out.println("Emp ID:"+empId);
		System.out.println("Emp Name:"+name);
		System.out.println("Emp Salary:"+salary);
	}
	public void work() {
		System.out.println("Employee working on assigned task");
	}
}

class Manager extends Employee{
   String department;
	Manager(int empId, String name, double salary,String department) {
		super(empId, name, salary);
		this.department=department;
	}
	
	public void approveLeave(String empName) {
		System.out.println("Employee Name :"+empName);
	}
	
	public void displayManagerDetails() {
		System.out.println("---------Manger Details---------");
		System.out.println("ID : "+empId);
		System.out.println("Name : "+name);
		System.out.println("Salary : "+salary);
		System.out.println("Department : "+department);
	}
}

public class User{
public static void main(String args[]) {
	
}
}
