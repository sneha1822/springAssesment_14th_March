package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.mysql.cj.xdevapi.PreparableStatement;

@Component

public class EmployeeDatabaseOperations {
	@Autowired
	DataBaseConnections dataBaseConnection;
	@Autowired
	@Qualifier("scannerBean1")
	Scanner scanner;

	public void insertEmployeeDetails() {

		System.out.println("connection established");

		System.out.println("Enter emp name");
		String name = scanner.next();
		System.out.println("Enter emp salary");
		double salary = scanner.nextDouble();
		System.out.println("Enter emp department number");
		int deptno = scanner.nextInt();

		String insert = "insert into employeedb.employee_details(name,salary,deptno) values(?,?,?)";

		try {

			// establishing a connection
			Connection connection = dataBaseConnection.mysqlDbConnection();

			// platform creation
			PreparedStatement preparedStatement = connection.prepareStatement(insert);

			// setting values

			preparedStatement.setString(1, name);
			preparedStatement.setDouble(2, salary);
			preparedStatement.setInt(3, deptno);

			// 4.execute query;
			int result = preparedStatement.executeUpdate();
			if (result != 0) {
				System.out.println("Data inserted sucessfully");
			} else {
				System.out.println("no data inserted");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	public void displayEmployeeDetails() {
		String select = "select * from employeedb.employee_details";

		try {

			// establishing a connection
			Connection connection = dataBaseConnection.mysqlDbConnection();

			// platform creation
			PreparedStatement ps = connection.prepareStatement(select);

			// setting value

			// 4.execute query;
			ResultSet resultSet = ps.executeQuery();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {
					System.out.println("Employee ID:" + resultSet.getInt("id"));
					System.out.println("Employee Name:" + resultSet.getString("name"));
					System.out.println("Employee Salary:" + resultSet.getDouble("salary"));
					System.out.println("Employee DeptNo:" + resultSet.getString("deptno"));
					System.out.println("-----------------------------------------");
				}
			} else {
				System.out.println("No data found");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	public void getEmployeeUsingID() {

		String select = "select * from employeedb.employee_details  emp where emp.id=?";

		System.out.println("Enter the id of the Employee");
		int id = scanner.nextInt();

		try {

			// establishing a connection
			Connection connection = dataBaseConnection.mysqlDbConnection();

			// platform creation
			PreparedStatement ps = connection.prepareStatement(select);

			ps.setInt(1, id);

			// setting value

			// 4.execute query;
			ResultSet resultSet = ps.executeQuery();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {
					System.out.println("Employee ID:" + resultSet.getInt("id"));
					System.out.println("Employee Name:" + resultSet.getString("name"));
					System.out.println("Employee Salary:" + resultSet.getDouble("salary"));
					System.out.println("Employee DeptNo:" + resultSet.getString("deptno"));
					System.out.println("-----------------------------------------");
				}
			} else {
				System.out.println("No data found");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}

	public void updateSalaryUsingDeptno() {
		String select = "UPDATE employeedb.employee_details SET salary = ? WHERE deptno = ?";

		System.out.println("Enter the deptartment no of the  Employee");
		int deptno = scanner.nextInt();
		System.out.println("Enter the Salary of the  Employee");
		double salary=scanner.nextDouble();

		try {

			// establishing a connection
			Connection connection = dataBaseConnection.mysqlDbConnection();

			// platform creation
			PreparedStatement ps = connection.prepareStatement(select);

			ps.setInt(1, deptno);
			ps.setDouble(2, salary);

			// setting value

			// 4.execute query;
			int result = ps.executeUpdate();
			if (result != 0) {
				System.out.println("Data updated sucessfully");
			} else {
				System.out.println("no data updated");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}
	
	public void deleteEmployeeUsingID() {

		String delete = "DELETE FROM employeedb.employee_details WHERE id = ?";

		System.out.println("Enter the id of the Employee");
		int id = scanner.nextInt();

		try {

			// establishing a connection
			Connection connection = dataBaseConnection.mysqlDbConnection();

			// platform creation
			PreparedStatement ps = connection.prepareStatement(delete);

			ps.setInt(1, id);

			// setting value

			// 4.execute query;
			int result = ps.executeUpdate();
			if (result != 0) {
				System.out.println("Data deleted sucessfully");
			} else {
				System.out.println("no data deleted");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}
	}
}
