package com.sasith.jenkinsdemo;

public class Main {

    public static void main(String[] args) {

        HelloService service = new HelloService();

        System.out.println(service.getMessage());
        System.out.println("2 + 3 = " + service.add(2, 3));
    }
}