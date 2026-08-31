package com.sasith.jenkinsdemo;

public class Main {

    public static void main(String[] args) {

        HelloService service = new HelloService();

        System.out.println(service.getMessage());
        System.out.println("4 + 5 = " + service.add(4, 5));
    }
}