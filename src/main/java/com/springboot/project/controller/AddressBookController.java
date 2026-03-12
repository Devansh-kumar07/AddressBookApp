package com.springboot.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot.project.model.Contact;
import com.springboot.project.service.AddressBookService;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;


    // UC1 - Add Contact
    @PostMapping("/add")
    public String addContact(@RequestBody Contact contact) {
        return service.addContact(contact);
    }


    // UC2 - View Contacts
    @GetMapping("/all")
    public List<Contact> getAllContacts() {
        return service.getAllContacts();
    }


    // UC3 - Edit Contact
    @PutMapping("/edit/{name}")
    public String editContact(@PathVariable String name,
                              @RequestBody Contact contact) {

        return service.editContact(name, contact);
    }


    // UC4 - Delete Contact
    @DeleteMapping("/delete/{name}")
    public String deleteContact(@PathVariable String name) {

        return service.deleteContact(name);
    }

}