package com.avani;



public class EmployeeTask {
	private int employeeId;
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public float getEmployeeSalary() {
		return employeeSalary;
	}
	public void setEmployeeSalary(float employeeSalary) {
		this.employeeSalary = employeeSalary;
	}
	private String employeeName;
	private float employeeSalary;
 public static void main(String[] args) {
	EmployeeTask employeeTask = new EmployeeTask();
	employeeTask.setEmployeeId(1);
	employeeTask.setEmployeeName("Avani");
	employeeTask.setEmployeeSalary(50000);
	
	System.out.println(employeeTask.getEmployeeId());
	System.out.println(employeeTask.getEmployeeName());
	System.out.println(employeeTask.getEmployeeSalary());
}
}
