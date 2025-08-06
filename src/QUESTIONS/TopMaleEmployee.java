//package QUESTIONS;

// WAP to find the number of Male Employees

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String gender;
    private String department;
    private double salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

     public Employee(String name, int age, String gender, String department, double salary) {
         this.name = name;
         this.age = age;
         this.gender = gender;
         this.department = department;
         this.salary = salary;
     }

     public Employee() {
        super();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class TopMaleEmployee {
    public static void main(String[] args) {

        List<Employee> employeeList = Arrays.asList(new Employee("John", 35, "Male", "IT", 60000),
                new Employee("Steve", 38, "Male", "IT", 75000),
                new Employee("Mike", 32, "Male", "IT", 90000),
                new Employee("David", 30, "Male", "HR", 70000),
                new Employee("Chris", 31, "Male", "HR", 85000),
                new Employee("Jake", 40, "Male", "HR", 95000),
                new Employee("Paul", 36, "Male", "Finance", 80000),
                new Employee("Tom", 33, "Male", "Finance", 78000),
                new Employee("Eric", 39, "Male", "Finance", 88000),
                new Employee("Riya", 39, "Female", "Finance", 86000),
                new Employee("Saniya", 39, "Female", "Finance", 78000));

        Map<String, List<Employee>> employeesByDept = employeeList.stream().filter(e -> e.getGender().equalsIgnoreCase("Male")).filter(e -> e.getAge() >= 30 && e.getAge() <= 40).collect(Collectors.groupingBy(Employee::getDepartment));

        Map<String, List<Employee>> topMaleEmployeesDept = new HashMap<>();

        employeesByDept.forEach((department, emplList) -> {
            List<Employee> top3Employees = emplList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).collect(Collectors.toList());
            topMaleEmployeesDept.put(department, top3Employees);
        });

        topMaleEmployeesDept.forEach((department, topEmployees) -> {
            System.out.println("Department"+ department);
            topEmployees.forEach(System.out::println);
        });
    }
}