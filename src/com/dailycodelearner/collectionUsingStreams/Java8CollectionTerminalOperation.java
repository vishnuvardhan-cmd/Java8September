package com.dailycodelearner.collectionUsingStreams;

import com.dailycodelearner.entity.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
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

    public static void summaryStatisticsOfAges(List<Integer> ages){
        IntSummaryStatistics intSummaryStatistics = ages.stream().mapToInt(Integer::intValue).summaryStatistics();

        System.out.println("sum : "+intSummaryStatistics.getSum() +", min : "+
                intSummaryStatistics.getMin() + ", max : "+intSummaryStatistics
                .getMax() + ", count : "+intSummaryStatistics
                .getCount()+", average : "+intSummaryStatistics.getAverage());
    }

    public static void findDuplicateElementsUsingSetAdd(List<Integer> ages){
        Set<Integer> set = new HashSet<>();

        ages.stream().filter(a->!set.add(a)).collect(Collectors.toSet()).forEach(System.out::println);
    }

    public static void findDuplicateElementsUsingCollecotsGroupingBy(List<Integer> ages){


        Set<Integer> collect = ages.stream()
                .collect(
                        Collectors.groupingBy(Function.identity(),
                                Collectors.counting())).entrySet()
                .stream().filter(data -> data.getValue() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());

        System.out.println(collect);
    }

    public static void findDuplicateElementsUsingCollectionsFrequency(List<Integer> ages){


        Set<Integer> collect = ages.stream()
                .filter(i->Collections.frequency(ages,i)>1)
                        .collect(Collectors.toSet());

        System.out.println(collect);
    }

}
