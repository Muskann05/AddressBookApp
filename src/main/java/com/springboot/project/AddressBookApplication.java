package com.springboot.project;

import com.springboot.project.console.AddressBookConsole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AddressBookApplication implements CommandLineRunner {

    @Autowired
    AddressBookConsole console;

    public static void main(String[] args) {
        SpringApplication.run(AddressBookApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("Welcome to Address Book");

        console.start();
    }
}