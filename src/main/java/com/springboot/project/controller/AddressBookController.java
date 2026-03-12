package com.springboot.project.controller;

import com.springboot.project.model.Contact;
import com.springboot.project.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    AddressBookService service;

    // Add Contact
    @PostMapping("/add")
    public Contact addContact(@RequestBody Contact contact) {
        return service.addContact(contact);
    }

    // Get All Contacts
    @GetMapping("/all")
    public List<Contact> getContacts() {
        return service.getAllContacts();
    }

    // Edit Contact
    @PutMapping("/edit/{name}")
    public boolean editContact(@PathVariable String name, @RequestBody Contact contact) {
        return service.editContact(name, contact);
    }

    // Delete Contact
    @DeleteMapping("/delete/{name}")
    public boolean deleteContact(@PathVariable String name) {
        return service.deleteContact(name);
    }
}