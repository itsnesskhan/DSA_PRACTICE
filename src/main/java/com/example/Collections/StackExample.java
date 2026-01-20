package com.example.Collections;

import java.util.*;

public class StackExample {

    public static void main(String[] args) {
        Stack<Employee> employees = new Stack<>(); // not recommended to use Stack class as it is synchronized and legacy class
        Deque<Employee> employees2 = new ArrayDeque<>(); // not recommended to use Stack class as it is synchronized and legacy class
        employees.add(new Employee(101, "Nasser Khan"));
        employees.add(new Employee(102, "Monit Malve"));
        employees.add(new Employee(103, "Ronit Sharma"));
        employees.add(new Employee(101, "Nasser Khan"));

        int index = 0;
        int removeIndex = 2; // which index you want to remove

        Iterator<Employee> employeeIterator = employees.iterator();
        while (employeeIterator.hasNext()) {
            if (index == removeIndex) {
                employeeIterator.remove();
            } else {
                System.out.println(employeeIterator.next());
                Employee employee = employeeIterator.next();
                System.out.println(employee);
                index++;
            }


        }
    }}
