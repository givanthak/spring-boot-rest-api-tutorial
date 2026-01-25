package com.staxrt.tutorial.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.staxrt.tutorial.dto.PageResponseDto;
import com.staxrt.tutorial.dto.UserResponseDto;
import com.staxrt.tutorial.exception.ResourceNotFoundException;
import com.staxrt.tutorial.exception.UserAlreadyExistException;
import com.staxrt.tutorial.model.User;
import com.staxrt.tutorial.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    // get all users

    public List<User> findAllUserse() {
        return userRepository.findAll();
    }

    // find user by Id
    public User findByUserId(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user with id " + id + " not found"));
    }

    // create user

    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistException("User already exist by email: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    // update User
    public User updateuser(Long userId, User userDetails) {
        User user = userRepository
                .findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found on :: " + userId));

        user.setEmail(userDetails.getEmail());
        user.setLastName(userDetails.getLastName());
        user.setFirstName(userDetails.getFirstName());
        user.setUpdatedAt(new Date());
        final User updatedUser = userRepository.save(user);
        return updatedUser;
    }

    //delete user

     public Map<String, Boolean> deleteUser(Long userId) {
        User user = userRepository
                .findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found on :: " + userId));

        userRepository.delete(user);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return response;
    }

    // pagination

    public PageResponseDto<UserResponseDto> getUsers(int page, int size, String sortBy, String direction) {
        org.springframework.data.domain.Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<User> userpage = userRepository.findAll(pageable);

        List<UserResponseDto> users = userpage.getContent()
                .stream()
                .map(user -> new UserResponseDto(
                        user.getId(), user.getFirstName(), user.getLastName(), user.getEmail()))
                .toList();

        return new PageResponseDto<>(users, userpage.getNumber(), userpage.getSize(), userpage.getTotalElements(),
                userpage.getTotalPages(), userpage.isFirst(), userpage.isLast());

    }

   

}
