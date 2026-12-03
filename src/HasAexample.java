class Department{
    private int deptID;
    private String deptName;
    private String location;

    public Department(int deptID, String deptName, String location) {
        this.deptID = deptID;
        this.deptName = deptName;
        this.location = location;
    }

    public int getDeptID() {
        return deptID;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getLocation() {
        return location;
    }
}
class Employee{
    private int empID;
    private String empName;
    private Department department=new Department(11,"Developer","Bangalore");

    public Employee(int empID, String empName, Department department) {
        this.empID = empID;
        this.empName = empName;
        this.department = department;
    }


    public void displayEmployee(){
        System.out.println(empName);
        System.out.println(department.getDeptID());
        System.out.println(department.getLocation());
    }
}

public class HasAexample {
    public static void main(String[] args) {
        Department department=new Department(111, "Software","Bangalore");
        Employee employee=new Employee(1111,"sakthisri",department);
employee.displayEmployee();
    }
}

