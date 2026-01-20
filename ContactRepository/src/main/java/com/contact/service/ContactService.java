package com.contact.service;

import com.contact.entity.Contact;

import java.util.List;

/**
 * The interface Contact service.
 */
public interface ContactService {
    /**
     * Gets user contact.
     *
     * @param id the id
     * @return the user contact
     */
    public List<Contact> getUserContact(Integer id);
}
