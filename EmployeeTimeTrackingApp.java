
import java.util.*;

class Employee {
 private int id;
 private String name;
 private int workHours;
 private int vacationDays;
 private int attendanceDays;

 public Employee(int id,String name,int workHours,int vacationDays,int attendanceDays) {
     this.id=id;
     this.name=name;
     this.workHours=workHours;
     this.vacationDays=vacationDays;
     this.attendanceDays=attendanceDays;
 }

 // Getters and Setters
 public int getId(){ 
	 return id;
	 }
 public String getName() {
	 return name; 
	 }
 public int getWorkHours() {
	 return workHours;
	 }
 public int getVacationDays() { 
	 return vacationDays; 
	 }
 public int getAttendanceDays() { 
	 return attendanceDays; 
	 }

 public void setName(String name) {
	 this.name=name; 
	 }
 public void setWorkHours(int workHours) { 
	 this.workHours=workHours; 
	 }
 
 public void setVacationDays(int vacationDays) { 
	 this.vacationDays=vacationDays;
	 }
 
 
 public void setAttendanceDays(int attendanceDays) { 
	 this.attendanceDays=attendanceDays; 
	 }

 @Override
 public String toString() {
     return "Employee{"+"ID=" +id+", Name='"+name+'\''+",Work Hours="+workHours+",Vacation Days="+vacationDays+",Attendance Days="+attendanceDays+'}';
 }
}


class EmployeeManager {
 private Map<Integer,Employee>employeeMap=new HashMap<>();


 public void addEmployee(Employee emp) {
     employeeMap.put(emp.getId(),emp);
     System.out.println("Employee added successfully!");
 }


 public void viewEmployees() {
     if (employeeMap.isEmpty()) {
         System.out.println(" No employees found..");
         return;
     }
     for (Employee emp:employeeMap.values()) {
         System.out.println(emp);
     }
 }

 
 public void updateEmployee(int id, String name, int workHours, int vacationDays, int attendanceDays) {
     Employee emp=employeeMap.get(id);
     if (emp!=null) {
         emp.setName(name);
         emp.setWorkHours(workHours);
         emp.setVacationDays(vacationDays);
         emp.setAttendanceDays(attendanceDays);
         System.out.println("Employee updated successfully!");
     } else {
         System.out.println(" Employee not found.");
     }
 }

 
 public void deleteEmployee(int id) {
     if (employeeMap.remove(id)!=null) {
         System.out.println("Employee deleted successfully!");
     } else {
         System.out.println("Employee not found.");
     }
 }
}

public class EmployeeTimeTrackingApp{
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     EmployeeManager manager=new EmployeeManager();
     int choice;

     do {
         System.out.println("\n===== Employee Time Tracking System =====");
         System.out.println("1.Add Employee");
         System.out.println("2.View All Employees");
         System.out.println("3.Update Employee");
         System.out.println("4.Delete Employee");
         System.out.println("5.Exit");
         System.out.print("Enter your choice:");
         choice=sc.nextInt();

         switch (choice) {
             case 1 -> {
                 System.out.print("Enter ID: ");
                 int id=sc.nextInt();
                 sc.nextLine();
                 System.out.print("Enter Name: ");
                 String name=sc.nextLine();
                 System.out.print("Enter Work Hours: ");
                 int hours=sc.nextInt();
                 System.out.print("Enter Vacation Days: ");
                 int vacation=sc.nextInt();
                 System.out.print("Enter Attendance Days: ");
                 int attendance=sc.nextInt();
                 manager.addEmployee(new Employee(id,name,hours,vacation,attendance));
             }
             case 2 -> manager.viewEmployees();
             case 3 -> {
                 System.out.print("Enter Employee ID to Update: ");
                 int id=sc.nextInt();
                 sc.nextLine();
                 System.out.print("Enter New Name: ");
                 String name=sc.nextLine();
                 System.out.print("Enter New Work Hours: ");
                 int hours=sc.nextInt();
                 System.out.print("Enter New Vacation Days: ");
                 int vacation=sc.nextInt();
                 System.out.print("Enter New Attendance Days: ");
                 int attendance=sc.nextInt();
                 manager.updateEmployee(id,name,hours,vacation,attendance);
             }
             case 4 -> {
                 System.out.print("Enter Employee ID to Delete: ");
                 int id=sc.nextInt();
                 manager.deleteEmployee(id);
             }
             case 5 -> System.out.println(" Exiting... Goodbye!");
             default -> System.out.println(" Invalid choice! Please try again.");
         }
     } while (choice!=5);
     sc.close();
 }
}
