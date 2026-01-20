package com.example.Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class HashMapQnA {


    public static void main(String[] args) {
        HashMap<Employee, Integer> employees= new LinkedHashMap<>();
        employees.put(new Employee(101, "Nasser Khan"),0);
        employees.put(new Employee(102,"Monit Malve"),1);
        employees.put(new Employee(103,"Ronit Sharma"),2);
        employees.put(new Employee(101, "Nasser"),3);

//        for(Map<Employee, Integer> map : employees.entrySet();

        Set<Map.Entry<Employee, Integer>> entries = employees.entrySet();
        entries.forEach(entry -> {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        });

    }

	
	

}
