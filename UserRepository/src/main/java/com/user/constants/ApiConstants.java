package com.user.constants;

import org.springframework.beans.factory.annotation.Value;

public interface ApiConstants {
    public static final String PROTOCOL = "${protocol}";
    public static final String CONTACT_CLIENT_SERVICE = "Contact-Client-Service";
    public static final String API_CONTACT_SERVICE = CONTACT_CLIENT_SERVICE + "/contact/";
}