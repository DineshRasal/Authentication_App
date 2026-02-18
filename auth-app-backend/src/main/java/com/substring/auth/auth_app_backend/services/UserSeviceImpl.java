package com.substring.auth.auth_app_backend.services;

import com.substring.auth.auth_app_backend.dtos.UserDtos;
import com.substring.auth.auth_app_backend.entities.Provider;
import com.substring.auth.auth_app_backend.entities.User;
import com.substring.auth.auth_app_backend.repositories.UserRepositry;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserSeviceImpl implements UserService{

    private final UserRepositry userRepositry;
    private final ModelMapper modelMapper;
    @Override
    public UserDtos createUser(UserDtos userDtos) {
        if (userDtos.getEmail() == null || userDtos.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (userRepositry.existsByEmail(userDtos.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        User user=modelMapper.map(userDtos,User.class);
        user.setProvider(userDtos.getProvider()!=null ?userDtos.getProvider(): Provider.LOCAL);
        User saveUser=userRepositry.save(user);

        return modelMapper.map(saveUser,UserDtos.class);
    }

    @Override
    public UserDtos getUserByEmail(String email) {
        return null;
    }

    @Override
    public UserDtos updateUser(UserDtos userDtos, String userId) {
        return null;
    }

    @Override
    public void deleteUser(String userId) {

    }

    @Override
    public UserDtos getUserById(String userId) {
        return null;
    }

    @Override
    public Iterable<UserDtos> getAllUsers() {

        return userRepositry
                .findAll()
                .stream()
                .map(user ->modelMapper.map(user, UserDtos.class))
                .toList();
    }
}
