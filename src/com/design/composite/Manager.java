package com.design.composite;

import java.util.*;

class Manager implements Employee {
    private String name;
    private List<Employee> employees = new ArrayList<>();

    public Manager(String name) {
        this.name = name;
    }

    public void add(Employee emp) {
        employees.add(emp);
    }

    public void showDetails() {
        System.out.println("Manager: " + name);
        for (Employee emp : employees) {
            emp.showDetails(); // SAME method call
        }
    }
}

//composite or group of objects , group of employees under manager
