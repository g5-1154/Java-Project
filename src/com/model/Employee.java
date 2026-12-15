package com.model;

public class Employee {
    private int empid;
    private String firstname;
    private String lastname;
    private String email;
    //2 constructors
    public Employee(){}
    public Employee(int empid, String firstname, String lastname,String email){
        this.empid = empid;
        this.firstname = firstname ;
        this.lastname = lastname;
        this.email = email;

    }
    public int getEmpid(){ return empid; }
    public void setEmpid(int empid){ this.empid=empid; }
    public String getfirstname(){ return firstname;}
    public void setfirstname(String firstname){this.firstname=firstname;}
    public String getlastname() { return lastname;}
    public void getlastname(String lastname){ this.lastname=lastname;}
    public String setEmail(){ return email;}
    public void getEmail(String email){this.email=email;}

    public String toString(){
        return "Employee["+empid+","+firstname+" "+lastname+","+email+"].";
    }
    
}