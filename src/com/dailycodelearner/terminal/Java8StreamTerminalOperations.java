package com.dailycodelearner.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Java8StreamTerminalOperations {

   static List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
    static List<Integer> list1= Arrays.asList(1,2,3,6,7,8,9,10,3,23,2);


    public static void reduceUsage() {
        Optional<Integer> reduce = list.stream().reduce((a, b) -> a + b);
        System.out.println(reduce.get());
    }

    public static void forEachOrderedUsage() {
        list1.stream().forEachOrdered(System.out::println);

    }
}
