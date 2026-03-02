package com.example.practicespringx.users;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(String name, String email) {
       User user = new User();

       user.setName(name);
       user.setEmail(email);

       return userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public void delete(Long id) {
        if(!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userRepository.deleteById(id);
    }

    public User update(Long id, UserDto dto) {
        User user = userRepository.findById(id).orElseThrow();

        if(dto.name() != null) {
            user.setName(dto.name());
        }

        if(dto.email() != null) {
            user.setEmail(dto.email());
        }

        return userRepository.save(user);
    }
}
