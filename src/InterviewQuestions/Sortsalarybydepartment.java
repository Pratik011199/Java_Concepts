package InterviewQuestions;

import java.util.*;
import java.util.stream.Collectors;

public class Sortsalarybydepartment {
    public static void main(String[] args) {
        List<Employee> empList1 = new ArrayList<>();
        empList1.add(new Employee(1234, "Pratik", 33, 90000, new Department("IT")));
        empList1.add(new Employee(1235, "Rahul", 35, 80000, new Department("Sale")));
        empList1.add(new Employee(1238, "Smruti", 31, 60000, new Department("Accounting")));
        empList1.add(new Employee(1237, "Ayush", 30, 70000, new Department("Sale")));
        empList1.add(new Employee(1236, "Saswat", 40, 40000, new Department("Accounting")));
        empList1.add(new Employee(1236, "Preeti", 41, 30000, new Department("Sale")));
        Map<Department, Employee> result =  empList1.stream().collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingLong(Employee::getSalary)), Optional::get)));
        result.entrySet().stream().forEach(e-> System.out.println("Department -> "+e.getKey()+"Employee -> "+e.getValue()));
  //Below Implementation using Map
        // Map<String,Employee> result1 = empList1.entrySet().stream().sorted(Comparator.comparing(e -> e.getValue().getSalary())).collect(Collectros.toMap(Map.Entry::getKey,Map.Entry::getValue,(oldVal,newVal)-> oldVal,LinkedHashMap::new));

    }
}
