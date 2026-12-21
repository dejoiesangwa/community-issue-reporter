package com.miniProjects.communityIssueReporter.Services;

import com.miniProjects.communityIssueReporter.Dtos.UserResponseDto;
import com.miniProjects.communityIssueReporter.Repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    private final UserRepository UserRepository;
    public UserService(UserRepository UserRepository){
        this.UserRepository = UserRepository;
    }
    public List<UserResponseDto> getAllUsers(){
        return UserRepository.findAll()
                .stream()
                .map(user -> new UserResponseDto(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getRole()
                ))
                .toList();
    }

}
