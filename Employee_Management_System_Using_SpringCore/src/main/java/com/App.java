package com;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mysql.cj.x.protobuf.MysqlxDatatypes.Scalar;

/**
 * Hello world!
 *
 */
public class App

{
	@Autowired
	@Qualifier("scannerBean1")
	static Scanner scanner;

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(DataBaseConnections.class);
		DataBaseConnections connection = context.getBean(DataBaseConnections.class);

		EmployeeDatabaseOperations operation = context.getBean(EmployeeDatabaseOperations.class);
		System.out.println("Enter the opration to be performed");
		int n = scanner.nextInt();
		switch (n) {
		case 1:
			operation.insertEmployeeDetails();
			break;
		case 2:
			operation.displayEmployeeDetails();
			break;
		case 3:
			operation.getEmployeeUsingID();
			break;
		case 4:
			operation.updateSalaryUsingDeptno();
			break;
		case 5:
			operation.deleteEmployeeUsingID();
			break;

		default:
			break;
		}
	}
}
