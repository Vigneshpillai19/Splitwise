package com.lld.splitwise.services;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.lld.splitwise.common.exceptions.InvalidDataException;
import com.lld.splitwise.common.exceptions.UserNotFoundException;
import com.lld.splitwise.models.dto.UserResponseDto;
import com.lld.splitwise.models.entity.User;
import com.lld.splitwise.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserResponseDto registerUser(String name, String username, String password) {
        String hashedPassword = BCrypt
                .withDefaults()
                .hashToString(12, password.toCharArray());

        final User user = User
                .builder()
                .name(name)
                .username(username)
                .password(hashedPassword)
                .build();

        final User regUser = userRepository.save(user);

        return UserResponseDto
                .builder()
                .id(regUser.getId())
                .username(regUser.getName())
                .build();
    }

    public UserResponseDto loginUser(UUID id, String password) {
        final User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("Invalid User"));

        boolean matched = BCrypt.verifyer().verify(password.toCharArray(), user.getPassword()).verified;

        if (matched) {
            return UserResponseDto
                    .builder()
                    .id(user.getId())
                    .username(user.getUsername())
                    .build();
        } else {
            throw new InvalidDataException("Invalid Credentials");
        }
    }

}
