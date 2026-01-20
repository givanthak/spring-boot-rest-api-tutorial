package com.staxrt.tutorial.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.staxrt.tutorial.dto.PageResponseDto;
import com.staxrt.tutorial.dto.UserResponseDto;
import com.staxrt.tutorial.model.User;
import com.staxrt.tutorial.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;



    public PageResponseDto<UserResponseDto> getUsers(int page, int size, String sortBy, String direction){
        org.springframework.data.domain.Sort sort =
        direction.equalsIgnoreCase("desc")
        ? Sort.by(sortBy).descending()
        : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<User> userpage = userRepository.findAll(pageable);

        List<UserResponseDto> users = userpage.getContent()
        .stream()
        .map(user -> new UserResponseDto(
            user.getId(), user.getFirstName(), user.getLastName(), user.getEmail())
        ).toList();

        return new PageResponseDto<>(users, userpage.getNumber(), userpage.getSize(), userpage.getTotalElements(), userpage.getTotalPages(), userpage.isFirst(), userpage.isLast());

    }

}
