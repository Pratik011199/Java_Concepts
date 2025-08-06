package InterviewQuestions;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

public class HighestSalary {
    public static void main(String[] args) {
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(1234, "Pratik",33 ,90000, new Department("IT")));
        empList.add(new Employee(1235, "Rahul", 35,80000, new Department("Sale")));
        empList.add(new Employee(1238, "Smruti",31, 60000, new Department("Accounting")));
        empList.add(new Employee(1237, "Ayush", 30, 70000, new Department("Sale")));
        empList.add(new Employee(1236, "Saswat",40,40000, new Department("Accounting")));
        empList.add(new Employee(1236, "Preeti",41,30000, new Department("Sale")));
        //Find the department wise counting of employees
       Map<Department,Long> deptwise=empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
     //  deptwise.forEach((department,counting)-> System.out.printf("Department:%s,Number of Employee:%d%n",department,counting));

        //Find the department name which has the highest number of employees
        Map<Department,Long> deptMap = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
       Department department =  deptMap.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        //System.out.println("department name ::"+department.getName());

        //Find the department name that these employers work for, where the number of employees in the department is over 3

        Map<Department,Long> depatmentMap = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
       depatmentMap.entrySet().stream().filter(entry -> entry.getValue()>3).forEach(System.out::println);

        //Find the department wise highest salary employee
        Map<Department, Optional<Employee>> highestSal  = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparingInt(Employee::getSalary))));
       highestSal.forEach((deprtment,empOpt) -> System.out.printf("Department:%s,Employee name:%s, Salary:%d%n",deprtment,empOpt.get().getName(),empOpt.get().getSalary())
       );
    }

}
