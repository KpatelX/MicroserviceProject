package com.user.userController;

import com.user.userService.UserService;
import com.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import static com.user.constants.ServiceConstants.ID;
import static com.user.constants.ServiceConstants.USER_URL;
import static com.user.constants.ServiceConstants.ID_PARAM;


/**
 * The type User controller.
 */
@RestController
@RequestMapping(USER_URL)
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Gets user.
     *
     * @param id the id
     * @return the user
     */
    @GetMapping(ID)
    public User getUser(@PathVariable(required = false, name = ID_PARAM) Integer id) {
        return userService.getUsers(id);
    }
}