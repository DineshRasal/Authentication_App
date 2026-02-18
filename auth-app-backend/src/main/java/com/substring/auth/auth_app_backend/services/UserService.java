package com.substring.auth.auth_app_backend.services;

import com.substring.auth.auth_app_backend.dtos.UserDtos;

public interface UserService {

    public  UserDtos createUser(UserDtos userDtos);

    UserDtos getUserByEmail(String email );

    UserDtos updateUser(UserDtos userDtos,String userId);

    void deleteUser(String userId);

    UserDtos getUserById(String userId);

    public Iterable<UserDtos> getAllUsers();
}
