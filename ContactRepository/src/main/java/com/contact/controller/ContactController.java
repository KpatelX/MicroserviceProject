package com.contact.controller;

import com.contact.entity.Contact;
import com.contact.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.contact.constant.ServiceConstant.CONTACT_URL;
import static com.contact.constant.ServiceConstant.USER_ID_PARAM;
import static com.contact.constant.ServiceConstant.ID_PARAM;


/**
 * The type Contact controller.
 */
@RestController
@RequestMapping(CONTACT_URL)
public class ContactController {
    @Autowired
    private ContactService contactService;

    /**
     * Gets user contact.
     *
     * @param id the id
     * @return the user contact
     */
    @GetMapping(USER_ID_PARAM)
    public List<Contact> getUserContact(@PathVariable(required = false, name = ID_PARAM) Integer id) {
        return this.contactService.getUserContact(id);
    }
}