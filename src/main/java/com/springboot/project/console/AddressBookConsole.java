package com.springboot.project.console;

import com.springboot.project.model.Contact;
import com.springboot.project.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AddressBookConsole {

    @Autowired
    AddressBookService service;

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1 Add Contact");
            System.out.println("2 Edit Contact");
            System.out.println("3 Delete Contact");
            System.out.println("4 Display Contacts");
            System.out.println("5 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                Contact contact = new Contact();

                System.out.print("First Name: ");
                contact.setFirstName(sc.nextLine());

                System.out.print("Last Name: ");
                contact.setLastName(sc.nextLine());

                System.out.print("Address: ");
                contact.setAddress(sc.nextLine());

                System.out.print("City: ");
                contact.setCity(sc.nextLine());

                System.out.print("State: ");
                contact.setState(sc.nextLine());

                System.out.print("Zip: ");
                contact.setZip(sc.nextLine());

                System.out.print("Phone: ");
                contact.setPhoneNumber(sc.nextLine());

                System.out.print("Email: ");
                contact.setEmail(sc.nextLine());

                service.addContact(contact);
            }

            else if (choice == 2) {

                System.out.print("Enter name to edit: ");
                String name = sc.nextLine();

                Contact updated = new Contact();

                System.out.print("New Address: ");
                updated.setAddress(sc.nextLine());

                System.out.print("New City: ");
                updated.setCity(sc.nextLine());

                System.out.print("New State: ");
                updated.setState(sc.nextLine());

                boolean result = service.editContact(name, updated);

                if(result)
                    System.out.println("Contact Updated");
                else
                    System.out.println("Contact Not Found");
            }

            else if (choice == 3) {

                System.out.print("Enter name to delete: ");
                String name = sc.nextLine();

                boolean result = service.deleteContact(name);

                if(result)
                    System.out.println("Contact Deleted");
                else
                    System.out.println("Contact Not Found");
            }

            else if (choice == 4) {

                service.getAllContacts().forEach(System.out::println);
            }

            else {
                break;
            }
        }
    }
}