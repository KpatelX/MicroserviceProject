package com.user.userService;

import com.user.entity.User;

/**
 * The interface User service.
 */
public interface UserService {

    /**
     * Gets users.
     *
     * @param id the id
     * @return the users
     */
    public User getUsers(Integer id);
}