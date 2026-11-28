import java.util.*;

class Main {

    public static int readInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("Invalid Enter ! please Enter a number");
                sc.nextLine();
            }
        }
    }

    public static double readDouble(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            }
            catch (InputMismatchException e) {
                System.out.println("invalid input ! please Enter a valid number");
                sc.nextLine();
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. delete Employee");
            System.out.println("6. Search Department");
            System.out.println("7. Sort Employee by Salary");
            System.out.println("8. Exit");

            System.out.println("Enter your choice: ");
            int choice = readInt(sc);
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter Employee id: ");
                    int id = readInt(sc);
                    sc.nextLine();

                    if (id <= 0) {
                        System.out.println("Employee ID must be positive!");
                        break;
                    }

                    if (dao.getEmployeeById(id) != null) {
                        System.out.println("Employee with id " + id + " already exists!");
                        break;
                    }

                    String name;
                    while (true) {
                        System.out.print("Enter your name: ");
                        name = sc.nextLine().trim();

                        if (!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
                            break;
                        }

                        System.out.println("Invalid name! Use letters and spaces only.");
                    }

                    String email;
                    while (true) {
                        System.out.println("Enter your Email: ");
                        email = sc.nextLine().trim();

                        if (email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                            break;
                        }

                        System.out.println("Invalid email! Please enter a valid email.");
                    }

                    String department;
                    while (true) {
                        System.out.print("Enter your Department: ");
                        department = sc.nextLine().trim();

                        if (!department.isEmpty() && department.matches("[a-zA-Z ]+")) {
                            break;
                        }

                        System.out.println("Invalid department! Use letters and spaces only.");
                    }

                    double salary;
                    while (true) {
                        System.out.println("Enter Salary: ");
                        salary = readDouble(sc);

                        if (salary > 0) {
                            break;
                        }

                        System.out.println("Salary must be greater than 0");
                    }

                    Employee employee = new Employee(id, name, email, department, salary);

                    if (dao.addEmployee(employee)) {
                        System.out.println("Employee added successfully!");
                    } else {
                        System.out.println("Employee was not added!");
                    }
                    break;

                case 2:

                    ArrayList<Employee> employees = dao.getAllEmployees();

                    if (employees.isEmpty()) {
                        System.out.println("no employees found. ");
                    }
                    else {
                        System.out.println("\n----- Employee List -----");

                        for (Employee emp : employees) {
                            System.out.println("Id: " + emp.getId());
                            System.out.println("Name: " + emp.getName());
                            System.out.println("Mail: " + emp.getEmail());
                            System.out.println("Department: " + emp.getDepartment());
                            System.out.println("Salary: " + emp.getSalary());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Enter Employee Id to search: ");
                    int searchid = readInt(sc);
                    sc.nextLine();

                    Employee emp = dao.getEmployeeById(searchid);

                    if (emp != null) {
                        System.out.println("\nEmployee Found.");
                        System.out.println("ID: " + emp.getId());
                        System.out.println("Name: " + emp.getName());
                        System.out.println("Email: " + emp.getEmail());
                        System.out.println("Department: " + emp.getDepartment());
                        System.out.println("Salary: " + emp.getSalary());
                    }
                    else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    System.out.println("Enter employee id to Update: ");
                    int updateid = readInt(sc);
                    sc.nextLine();

                    if (updateid <= 0) {
                        System.out.println("Employee ID must be positive!");
                        break;
                    }

                    if (dao.getEmployeeById(updateid) == null) {
                        System.out.println("Employee not found!");
                        break;
                    }

                    String newName;
                    while (true) {
                        System.out.print("Enter new name: ");
                        newName = sc.nextLine().trim();

                        if (!newName.isEmpty() && newName.matches("[a-zA-Z ]+")) {
                            break;
                        }

                        System.out.println("Invalid name! Use letters and spaces only.");
                    }

                    String newEmail;
                    while (true) {
                        System.out.println("Enter new Email: ");
                        newEmail = sc.nextLine().trim();

                        if (newEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                            break;
                        }

                        System.out.println("Invalid Email ! Please Enter a valid Email");
                    }

                    String newDepartment;
                    while (true) {
                        System.out.println("Enter new Department: ");
                        newDepartment = sc.nextLine().trim();

                        if (!newDepartment.isEmpty() && newDepartment.matches("[a-zA-Z ]+")) {
                            break;
                        }

                        System.out.println("Invalid department! Use letters and spaces only.");
                    }

                    double newsalary;
                    while (true) {
                        System.out.println("Enter new Salary: ");
                        newsalary = readDouble(sc);
                        sc.nextLine();

                        if (newsalary > 0) {
                            break;
                        }

                        System.out.println("Salary must be greater than 0");
                    }

                    Employee updated = new Employee(updateid, newName, newEmail, newDepartment, newsalary);

                    if (dao.updateEmployee(updateid, updated)) {
                        System.out.println("Employee updated successfully!");
                    }
                    else {
                        System.out.println("Update failed!");
                    }
                    break;

                case 5:
                    System.out.println("Enter Employee id to delete: ");
                    int deleteId = readInt(sc);
                    sc.nextLine();

                    if (dao.deleteEmployee(deleteId)) {
                        System.out.println("Employee deleted succesfully!");
                    }
                    else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 6:
                    System.out.println("Enter Department");
                    String searchdepartment = sc.nextLine().trim();

                    if (searchdepartment.isEmpty()) {
                        System.out.println("Department cannot be empty!");
                        break;
                    }

                    ArrayList<Employee> deptList = dao.searchByDepartment(searchdepartment);

                    if (deptList.isEmpty()) {
                        System.out.println("no employee found in this department !");
                    }
                    else {
                        for (Employee e : deptList) {
                            System.out.println("\nEmployee Found");
                            System.out.println("ID: " + e.getId());
                            System.out.println("Name: " + e.getName());
                            System.out.println("Email: " + e.getEmail());
                            System.out.println("Department: " + e.getDepartment());
                            System.out.println("Salary: " + e.getSalary());
                        }
                    }
                    break;

                case 7:
                    ArrayList<Employee> sorted = dao.getEmployeesSortedBySalary();

                    if (sorted.isEmpty()) {
                        System.out.println("No employees found!");
                        break;
                    }

                    System.out.println("Employees sorted by salary!");

                    for (Employee e : sorted) {
                        System.out.println(
                                "ID: " + e.getId()
                                        + ", Name: " + e.getName()
                                        + ", Department: " + e.getDepartment()
                                        + ", Salary: " + e.getSalary()
                        );
                    }
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}