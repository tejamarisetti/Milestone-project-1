package com.exam.onlineexam.service;

import com.exam.onlineexam.dto.UserScoreDto;
import com.exam.onlineexam.model.User;
import com.exam.onlineexam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users with their last scores
    public List<User> getAllUsersWithScores() {
        return userRepository.findAll();
    }

    // Get all users mapped to DTO with email + score
    public List<UserScoreDto> getAllScores() {
        return userRepository.findAll().stream()
                .map(u -> new UserScoreDto(u.getEmail(), u.getLastScore())) // assuming lastScore field
                .sorted((a, b) -> b.getScore() - a.getScore()) // descending
                .collect(Collectors.toList());
    }
}
