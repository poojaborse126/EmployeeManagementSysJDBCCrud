
package com.test;

import java.util.Scanner;

public class EmployeeOperationsMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		EmployeeOperations op = new EmployeeOperations();

		int choice;

		do {

			System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");

			System.out.println("1. Add Employee" + "                      " + "11. Salary Greater Than");
			System.out.println("2. Display All Employees"+ "             " + "12. Salary Less Than");
			System.out.println("3. Search Employee By ID"+ "             " +"13. Salary Range");
			System.out.println("4. Update Employee Details"+ "           " +"14. Highest Salary Employee");
			System.out.println("5. Delete Employee"+ "                   " +"15. Lowest Salary Employee");
			System.out.println("6. Search Employee By Name"+ "           " +"16. Total Employee Count");
			System.out.println("7. Search Employee By Email"+ "          " +"17. Sort Employees By Salary");
			System.out.println("8. Search Employee By Department"+ "     " +"18. Sort Employees By Name");
			System.out.println("9. Search Employee By City"+ "           " +"19. Update Employee Salary");
			System.out.println("10. Search Employee By Designation"+ "   " +"20. Update Employee Department");
			
			System.out.println("\n......... BONUS OPERATIONS ..........");

			System.out.println("21. Second Highest Salary");
			System.out.println("22. Third Highest Salary");
			System.out.println("23. Department Wise Employee Count");
			System.out.println("24. Experience More Than 5 Years");
			System.out.println("25. Average Salary");
			System.out.println("26. Top 3 Highest Paid Employees");
			System.out.println("27. Delete Employees Below Salary");
			System.out.println("28. Names Starting With A");
			System.out.println("29. Department With Maximum Employees");

			System.out.println("0. Exit");

			System.out.print("\nEnter Your Choice: ");

			try {
				choice = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Enter Valid Choice!");
				choice = -1;
			}

			try {

				switch (choice) {

				case 1:
					op.addEmployee();
					break;

				case 2:
					op.getAllEmployees();
					break;

				case 3:
					System.out.print("Enter Employee ID: ");
					op.getEmployeeById(Integer.parseInt(sc.nextLine()));
					break;

				case 4:
					System.out.print("Enter Employee ID: ");
					op.updateEmployee(Integer.parseInt(sc.nextLine()));
					break;

				case 5:
					System.out.print("Enter Employee ID: ");
					op.deleteEmployee(Integer.parseInt(sc.nextLine()));
					break;

				case 6:
					System.out.print("Enter Employee Name: ");
					op.getEmployeeByName(sc.nextLine());
					break;

				case 7:
					System.out.print("Enter Employee Email: ");
					op.getEmployeeByEmail(sc.nextLine());
					break;

				case 8:
					System.out.print("Enter Department: ");
					op.getEmployeeByDepartment(sc.nextLine());
					break;

				case 9:
					System.out.print("Enter City: ");
					op.getEmployeeByCity(sc.nextLine());
					break;

				case 10:
					System.out.print("Enter Designation: ");
					op.getEmployeeByDesignation(sc.nextLine());
					break;

				case 11:
					System.out.print("Enter Salary: ");
					op.getEmployeesBySalaryGreaterThan(Double.parseDouble(sc.nextLine()));
					break;

				case 12:
					System.out.print("Enter Salary: ");
					op.getEmployeesBySalaryLessThan(Double.parseDouble(sc.nextLine()));
					break;

				case 13:
					System.out.print("Enter Minimum Salary: ");
					double min = Double.parseDouble(sc.nextLine());

					System.out.print("Enter Maximum Salary: ");
					double max = Double.parseDouble(sc.nextLine());

					if (min <= max) {
						op.getEmployeesBySalaryRange(min, max);
					} else {
						System.out.println("Invalid Salary Range!");
					}
					break;

				case 14:
					op.getHighestSalaryEmployee();
					break;

				case 15:
					op.getLowestSalaryEmployee();
					break;

				case 16:
					op.getTotalEmployeeCount();
					break;

				case 17:
					op.sortEmployeesBySalary();
					break;

				case 18:
					op.sortEmployeesByName();
					break;

				case 19:
					System.out.print("Enter Employee ID: ");
					int eid = Integer.parseInt(sc.nextLine());

					System.out.print("Enter New Salary: ");
					double salary = Double.parseDouble(sc.nextLine());

					op.updateEmployeeSalary(eid, salary);
					break;

				case 20:
					System.out.print("Enter Employee ID: ");
					int id = Integer.parseInt(sc.nextLine());

					System.out.print("Enter New Department: ");
					String dept = sc.nextLine();

					op.updateEmployeeDepartment(id, dept);
					break;

				case 21:
					op.getSecondHighestSalaryEmployee();
					break;

				case 22:
					op.getThirdHighestSalaryEmployee();
					break;

				case 23:
					op.getDepartmentWiseEmployeeCount();
					break;

				case 24:
					op.getEmployeesWithMoreThanFiveYearsExperience();
					break;

				case 25:
					op.getAverageSalary();
					break;

				case 26:
					op.getTopThreeHighestPaidEmployees();
					break;

				case 27:
					System.out.print("Enter Salary: ");
					op.deleteEmployeesBelowSalary(Double.parseDouble(sc.nextLine()));
					break;

				case 28:
					op.getEmployeesWhoseNamesStartWithA();
					break;

				case 29:
					op.getDepartmentWithMaximumEmployees();
					break;

				case 0:
					System.out.println("Thank You!");
					System.out.println("Application Closed.");
					break;

				default:
					if (choice != -1) {
						System.out.println("Invalid Choice!");
					}
				}

			} catch (NumberFormatException e) {
				System.out.println("Please Enter Valid Numeric Value!");
			}

		} while (choice != 0);

		sc.close();
	}
}
