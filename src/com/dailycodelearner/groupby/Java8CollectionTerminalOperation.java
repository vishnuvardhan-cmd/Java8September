package com.dailycodelearner.groupby;

import com.dailycodelearner.entity.Employee;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Java8CollectionTerminalOperation {

    public static void groupByEmployeeAgeAndDistinctByNames(List<Employee> emplist){

        Map<Integer, Set<Employee>> collect = emplist.stream().collect(Collectors.groupingBy(Employee::getAge, TreeMap::new,Collectors.toSet()));
        System.out.println(collect);
    }

    public static void groupByEmployeeAgeAndDistinctByNamesReversed(List<Employee> emplist){

        Map<Integer, Set<Employee>> collect = emplist.stream().collect(Collectors.groupingBy(Employee::getAge, TreeMap::new,Collectors.toSet())).descendingMap();
        System.out.println(collect);
    }
}
