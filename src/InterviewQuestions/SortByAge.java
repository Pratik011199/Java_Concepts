package InterviewQuestions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SortByAge {
    public static void main(String[] args) {
        List<Employee> empList1 = new ArrayList<>();
        empList1.add(new Employee(1234, "Pratik",33 ,90000, new Department("IT")));
        empList1.add(new Employee(1235, "Rahul", 35,80000, new Department("Sale")));
        empList1.add(new Employee(1238, "Smruti",31, 60000, new Department("Accounting")));
        empList1.add(new Employee(1237, "Ayush", 30, 70000, new Department("Sale")));
        empList1.add(new Employee(1236, "Saswat",40,40000, new Department("Accounting")));
        empList1.add(new Employee(1236, "Preeti",41,30000, new Department("Sale")));
       // List<Employee> result = empList1.stream().sorted(Comparator.comparingLong(Employee::getAge)).collect(Collectors.toList());
        List<Employee> result = empList1.stream().sorted(Comparator.comparingLong(Employee::getAge).reversed()).collect(Collectors.toList());
//        for(Employee e : result){
//            System.out.println(e);
//        }
        result.forEach(System.out::println);
    }

}
