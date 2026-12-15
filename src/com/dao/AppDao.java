package com.dao;

public class AppDao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1.Add a new employee");
            System.out.println("2.Delete employees");
            System.out.println("3.List all employee");
            System.out.println("4.Edit employee");
            System.out.println("5.To view one employee");
            System.out.println("6.Exit");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter employee id");
                    int empid = sc.nextInt();
                    System.out.println("Enter employee first name");
                    String firstname = sc.next();
                    System.out.println("Enter employee last name");
                    String lastname = sc.next();
                    System.out.println("Enter employee email");
                    String email = sc.next();
                    Employee emp = new Employee(empid,firstname,lastname,email);
                    EmployeeDao.addEmployee(emp);
                    break;
                case 2:
                    System.out.println("Enter employee id to delete");
                    int empidToDelete = sc.nextInt();
                    EmployeeDao.deleteEmployee(empidToDelete);
                    break;
                case 3:
                    List<Employee> employees = EmployeeDao.getAllEmployees();
                    for(Employee e : employees){
                        System.out.println(e);
                    }
                    break;
                case 4:
                    System.out.println("Enter employee id to edit");
                    int empidToEdit = sc.nextInt();
                    Employee empToEdit = EmployeeDao.getEmployeeById(empidToEdit);
                    if(empToEdit != null){
                        System.out.println("Enter new first name");
                        String newFirstname = sc.next();
                        System.out.println("Enter new last name");
                        String newLastname = sc.next();
                        System.out.println("Enter new email");
                        String newEmail = sc.next();
                        empToEdit.setfirstname(newFirstname);
                        empToEdit.setlastname(newLastname);
                        empToEdit.setEmail(newEmail);
                        EmployeeDao.updateEmployee(empToEdit);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 5:
                    System.out.println("Enter employee id to view");
                    int empidToView = sc.nextInt();
                    Employee empToView = EmployeeDao.getEmployeeById(empidToView);
                    if(empToView != null){
                        System.out.println(empToView);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
