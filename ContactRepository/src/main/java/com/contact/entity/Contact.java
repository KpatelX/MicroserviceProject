package com.contact.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The type Contact.
 */
public class Contact {

    @JsonProperty("contact_id")
    private Integer contactId;

    @JsonProperty("contact")
    private String contact;

    @JsonProperty("contact_type")
    private String contactType;

    @JsonProperty("user_id")
    private Integer userId;


    /**
     * Instantiates a new Contact.
     */
    public Contact() {
    }

    /**
     * Instantiates a new Contact.
     *
     * @param contactId   the contact id
     * @param contact     the contact
     * @param contactType the contact type
     * @param userId      the user id
     */
    public Contact(Integer contactId, String contact, String contactType, Integer userId) {
        this.contactId = contactId;
        this.contact = contact;
        this.contactType = contactType;
        this.userId = userId;
    }

    /**
     * Gets contact id.
     *
     * @return the contact id
     */
    public Integer getContactId() {
        return contactId;
    }

    /**
     * Sets contact id.
     *
     * @param contactId the contact id
     */
    public void setContactId(Integer contactId) {
        this.contactId = contactId;
    }

    /**
     * Gets contact.
     *
     * @return the contact
     */
    public String getContact() {
        return contact;
    }

    /**
     * Sets contact.
     *
     * @param contact the contact
     */
    public void setContact(String contact) {
        this.contact = contact;
    }

    /**
     * Gets contact type.
     *
     * @return the contact type
     */
    public String getContactType() {
        return contactType;
    }

    /**
     * Sets contact type.
     *
     * @param contactType the contact type
     */
    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    /**
     * Gets user id.
     *
     * @return the user id
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * Sets user id.
     *
     * @param userId the user id
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}