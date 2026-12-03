package EmployeeManagement;

public class Employee {

	private int id;
	private String nameString;
	private String departmentString;
	private double salary;
	
	public Employee(int id, String nameString, String departmentString, double salary) {
		super();
		this.id = id;
		this.nameString = nameString;
		this.departmentString = departmentString;
		this.salary = salary;
	}
	
	public int compare(Employee e1, Employee e2) {
        if (e1.getSalary() < e2.getSalary()) {
            return -1;
        }

        if (e1.getSalary() > e2.getSalary()) {
            return 1;
        }

        return 0;
    }
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNameString() {
		return nameString;
	}
	public void setNameString(String nameString) {
		this.nameString = nameString;
	}
	public String getDepartmentString() {
		return departmentString;
	}
	public void setDepartmentString(String departmentString) {
		this.departmentString = departmentString;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", nameString=" + nameString + ", departmentString=" + departmentString
				+ ", salary=" + salary + "]";
	}

	
	
	
}
