import com.dailycodelearner.entity.Employee;
import com.dailycodelearner.collectionUsingStreams.Java8CollectionTerminalOperation;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Employee> employeeList = new ArrayList<>();


        employeeList.add(new Employee("Vishnu", 26, Arrays.asList("Hyderabad", "Mumbai")));
        employeeList.add(new Employee("Kiran", 22, Arrays.asList("Delhi")));
        employeeList.add(new Employee("Anjali", 26, Arrays.asList("Mumbai", "Chennai")));
        employeeList.add(new Employee("Rahul", 22, Arrays.asList("Bangalore")));
        employeeList.add(new Employee("Sneha", 30, Arrays.asList("Pune")));
        employeeList.add(new Employee("Arjun", 30, Arrays.asList("Kolkata", "Delhi")));
        employeeList.add(new Employee("Priya", 28, Arrays.asList("Mumbai")));
        employeeList.add(new Employee("Ravi", 22, Arrays.asList("Hyderabad", "Pune")));
        employeeList.add(new Employee("Neha", 26, Arrays.asList("Chennai")));
        employeeList.add(new Employee("Rahul", 22, Arrays.asList("Bangalore", "Delhi")));
        employeeList.add(new Employee("Sneha", 30, Arrays.asList("Pune", "Mumbai")));
        employeeList.add(new Employee("Arjun", 30, Arrays.asList("Kolkata")));
        employeeList.add(new Employee("Priya", 28, Arrays.asList("Bangalore")));
        employeeList.add(new Employee("Ravi", 22, Arrays.asList("Hyderabad")));
        employeeList.add(new Employee("Neha", 26, Arrays.asList("Chennai", "Delhi")));

        List<Integer> collect = employeeList.stream().map(Employee::getAge).collect(Collectors.toList());
        Java8CollectionTerminalOperation.summaryStatisticsOfAges(collect);

        Java8CollectionTerminalOperation.findDuplicateElementsUsingSetAdd(collect);

        Java8CollectionTerminalOperation.findDuplicateElementsUsingCollecotsGroupingBy(collect);

        Java8CollectionTerminalOperation.findDuplicateElementsUsingCollectionsFrequency(collect);

    }
}