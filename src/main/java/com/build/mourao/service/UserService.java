package com.build.mourao.service;

import com.build.mourao.controller.CreateUserDto;
import com.build.mourao.controller.UpdateUserDto;
import com.build.mourao.entity.User;
import com.build.mourao.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Long createUser(CreateUserDto createUserDto) {

        //DTO - > ENTITY
        var entity = new User(
        null,
        createUserDto.username(),
        createUserDto.email(),
        createUserDto.password(),
        Instant.now(),
        null);

        var userSaved = userRepository.save(entity);
        return userSaved.getUserId();
    }

    public Optional<User> getUsedById(Long userId){

        return userRepository.findById(userId);

    }
    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public void updateUserById(Long userId,
                               UpdateUserDto updateUserDto){
        var userExists = userRepository.findById(userId);

        if (userExists.isPresent()) {
            var user = userExists.get();

            if (updateUserDto.username() != null){
                user.setUsername(updateUserDto.username());
            }

            if (updateUserDto.password() != null){
                user.setPassword(updateUserDto.password());
            }

            userRepository.save(user);
        }
    }


    public void deleteById(Long userId){
        var userExists = userRepository.existsById(userId);

        if ((userExists)
        ) {
            userRepository.deleteById(userId);
        }
    }
}
