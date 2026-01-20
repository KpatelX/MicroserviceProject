package com.user.userService.UserServiceImpl;

import com.user.constants.ApiConstants;
import com.user.entity.User;
import com.user.userService.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * The type User service.
 */
@Service
public class UserServiceImpl implements UserService {

    private final RestTemplate appRestClient;

    private List<User> userList = new ArrayList<>(List.of(new User(1, "Kartik patel", "9988776655", "kartik123@gmail.com", new ArrayList<>()), new User(2, "Rajesh patel", "878776655", "Rajeshpatel123@gmail.com", new ArrayList<>()), new User(3, "Mohit patel", "6655459655", "Mohitpatel123@gmail.com", new ArrayList<>()), new User(4, "Shreyash patel", "1122776655", "Shreyashpatel123@gmail.com", new ArrayList<>())));

    /**
     * Instantiates a new User service.
     *
     * @param appRestClient the app rest client
     */
    public UserServiceImpl(RestTemplate appRestClient) {
        this.appRestClient = appRestClient;
    }

    @Value(ApiConstants.PROTOCOL)
    private String protocol;

    @Override
    public User getUsers(Integer id) {
        User response = new User(null, "", "", "", new ArrayList<>());
        User user = userList.stream().filter(usr -> usr.getId().equals(id)).findAny().orElse(null);
        if (user != null) {
            response = user;
            List contactList = appRestClient.getForObject(protocol + "://" + ApiConstants.API_CONTACT_SERVICE + id, List.class);
            response.setContacts(contactList);
        }
        return response;
    }
}