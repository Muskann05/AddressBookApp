package com.springboot.project.service;

import com.springboot.project.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private List<Contact> contactList = new ArrayList<>();

    // Add Contact
    public Contact addContact(Contact contact) {
        contactList.add(contact);
        return contact;
    }

    // Get All Contacts
    public List<Contact> getAllContacts() {
        return contactList;
    }

    // Edit Contact
    public boolean editContact(String name, Contact updated) {

        for (Contact c : contactList) {

            if (c.getFirstName().equalsIgnoreCase(name)) {

                c.setLastName(updated.getLastName());
                c.setCity(updated.getCity());
                c.setState(updated.getState());

                return true;
            }
        }

        return false;
    }

    // Delete Contact
    public boolean deleteContact(String name) {

        for (Contact c : contactList) {

            if (c.getFirstName().equalsIgnoreCase(name)) {
                contactList.remove(c);
                return true;
            }
        }

        return false;
    }
}