package com.contact.service.serviceImpl;

import com.contact.entity.Contact;
import com.contact.service.ContactService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    ArrayList<Contact> contactList = new ArrayList<>(List.of(new Contact(1, "8787655678", "OFFICE", 1), new Contact(2, "5437655678", "HOME", 2), new Contact(3, "1237655678", "FAMILY", 3)
            , new Contact(4, "7777655678", "OFFICE", 1), new Contact(5, "3337655678", "HOME", 3),
            new Contact(6, "2227655678", "FAMILY", 4), new Contact(7, "0097655678", "SELF", 4), new Contact(8, "5557655678", "WIFE", 2)));

    public List<Contact> getUserContact(Integer id) {
        return contactList.stream().filter(contact -> contact.getUserId().equals(id)).toList();
    }
}