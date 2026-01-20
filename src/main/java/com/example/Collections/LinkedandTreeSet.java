package com.example.Collections;


import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class LinkedandTreeSet {
    public static void main(String[] args) {

        TreeSet<Employee> employees = new TreeSet<>();
        employees.add(new Employee(101, "Nasser Khan"));
        employees.add(new Employee(102,"Monit Malve"));
        employees.add(new Employee(103,"Ronit Sharma"));
        employees.add(new Employee(101, "Nasser"));
//        employees.add(null);  // TreeSet doesn't allow null elements

        for (Employee emp : employees) {
            System.out.println(emp);
        }


    }
}
