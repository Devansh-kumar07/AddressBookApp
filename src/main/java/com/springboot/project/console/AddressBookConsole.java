package com.springboot.project.console;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AddressBookConsole implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {

        System.out.println("Address Book Application Started");

    }

}