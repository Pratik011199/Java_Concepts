package InterviewQuestions.Part1;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8MethodCheatSheet {

    public static void main(String[] args) {
        List<Employee1> employees = EmployeeDatabase.getAllEmployees();
        //employees.forEach(e -> System.out.println(e.getName()+":"+e.getSalary()));
       // employees.stream().forEach(System.out::println);
        //Map<Integer, String> developmentEmployees =  employees.stream().filter(e->e.getDept().equals("Development") && e.getSalary() > 80000).collect(Collectors.toMap(Employee1::getId,Employee1::getName));
       // System.out.println(developmentEmployees);
        //map
        //distinct
//        List<String> depts = employees.stream()
//                .map(Employee1::getDept)
//                .distinct()
//                .collect(Collectors.toList());
//        System.out.println(depts);

//        List<Stream<String>> projectNames = employees.stream()
//                .map(e -> e.getProjects()
//                        .stream().map(p -> p.getName())).collect(Collectors.toList());
        //flatMap

        List<String> projects = employees.stream()
                .flatMap(e -> e.getProjects().stream())
                .map(p -> p.getName()).distinct()
                .collect(Collectors.toList());

        System.out.println(projects);


    }
}
