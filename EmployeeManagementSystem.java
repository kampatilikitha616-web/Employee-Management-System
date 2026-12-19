import java.util.Scanner;
class Employee {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int id, choice;
String name;
double salary;
System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
System.out.println("1. Add Employee");
System.out.println("2. View Employee");
System.out.print("Enter choice: ");
choice = sc.nextInt();
if (choice == 1) {
System.out.print("Enter ID: ");
id = sc.nextInt();
sc.nextLine();
System.out.print("Enter Name: ");
name = sc.nextLine();
System.out.print("Enter Salary: ");
salary = sc.nextDouble();
System.out.println("Employee Added Successfully!");
System.out.println("ID: " + id);
System.out.println("Name: " + name);
System.out.println("Salary: " + salary);
}
else if (choice == 2) {
System.out.println("No Employee Details Available");
}
else {
System.out.println("Invalid Choice");
}
    
}
}
 

