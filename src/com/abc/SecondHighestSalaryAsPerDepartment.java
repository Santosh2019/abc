package com.abc;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    double salary;
    String name;
    String department;

    public Employee(double salary, String name, String department) {
        this.salary = salary;
        this.name = name;
        this.department = department;
    }

    public double getsalary() {
        return salary;
    }

    public void setsalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "salary=" + salary +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}

public class SecondHighestSalaryAsPerDepartment {
    public static void main(String[] args) {
        List<Employee> employeeList = Arrays.asList(
                new Employee(123455.3, "Santosh", "IT"),
                new Employee(143455.3, "Rohit", "IT"),
                new Employee(13455.3, "Sarvagnya", "Sales"),
                new Employee(183455.3, "Digya", "Sales"));
        Map<String, Employee> secondHighestSalary = employeeList.stream().collect(Collectors.groupingBy(
                Employee::getDepartment, Collectors.collectingAndThen(
                        Collectors.toList(), salary -> salary.stream().sorted(
                                Comparator.comparingDouble(Employee::getsalary).reversed()).skip(1)
                                .findFirst().orElse(null)
                )));
        secondHighestSalary.forEach((dept, employee) -> {
            System.out.println("Department : " + dept + " : Name :" + employee.getName() + ": Salary :" + employee.getsalary());
        });
    }
}
