package com.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

import com.model.Employee;

public class EmployeeDao{
    private Connection connection;
    public EmployeeDao(Connection connection){ this.connection = connection;}
    public Employee getEmployee(int empid){
        try{
            Statement stat = connection.createStatement();
            String query = "select * from employee where empid="+empid;
            ResultSet resultSet = stat.executeQuery(query);
            if(resultSet.next())//1 row exist
            {
                int empidDb= resultSet.getInt("empid");
                String fname = resultSet.getString("firstname");
                String lname = resultSet.getString("lastname");
                String email = resultSet.getString("email");
                Employee employee = new Employee(empidDb,fname,lname,email);
                return employee;
            }

        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}