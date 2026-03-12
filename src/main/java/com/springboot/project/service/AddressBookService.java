package com.springboot.project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.project.model.Contact;

@Service
public class AddressBookService {

    private List<Contact> contacts = new ArrayList<>();


    // UC1 - Add Contact
    public String addContact(Contact contact) {
        contacts.add(contact);
        return "Contact Added Successfully";
    }


    // UC2 - View All Contacts
    public List<Contact> getAllContacts() {
        return contacts;
    }


    // UC3 - Edit Contact
    public String editContact(String firstName, Contact updatedContact) {

        for (Contact c : contacts) {

            if (c.getFirstName().equalsIgnoreCase(firstName)) {

                c.setLastName(updatedContact.getLastName());
                c.setAddress(updatedContact.getAddress());
                c.setCity(updatedContact.getCity());
                c.setState(updatedContact.getState());
                c.setZip(updatedContact.getZip());
                c.setPhone(updatedContact.getPhone());
                c.setEmail(updatedContact.getEmail());

                return "Contact Updated Successfully";
            }
        }

        return "Contact Not Found";
    }


    // UC4 - Delete Contact
    public String deleteContact(String firstName) {

        for (Contact c : contacts) {

            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                contacts.remove(c);
                return "Contact Deleted Successfully";
            }
        }

        return "Contact Not Found";
    }

}