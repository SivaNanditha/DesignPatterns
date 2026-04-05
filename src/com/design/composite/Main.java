package com.design.composite;

public class Main {
    public static void main(String[] args) {

        Employee dev1 = new Developer("Alice");
        Employee dev2 = new Developer("Bob");

        Manager manager = new Manager("John");
        manager.add(dev1);
        manager.add(dev2);

        Manager director = new Manager("Mike");
        director.add(manager);

        director.showDetails();
    }
}

//Director
//↓
//Manager (John)
//↓
//Developer (Alice)
//Developer (Bob)