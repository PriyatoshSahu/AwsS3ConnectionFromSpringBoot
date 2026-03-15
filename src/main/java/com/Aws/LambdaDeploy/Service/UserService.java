package com.Aws.LambdaDeploy.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Aws.LambdaDeploy.Dto.UserRequest;
import com.Aws.LambdaDeploy.Dto.UserResponse;
import com.Aws.LambdaDeploy.Entity.User;
import com.Aws.LambdaDeploy.Entity.UserStatus;
import com.Aws.LambdaDeploy.Mapper.UserMapper;
import com.Aws.LambdaDeploy.Repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	private UserRepository userRepository;
	private UserMapper userMapper;
	
//	new commit
	
	public UserService(UserRepository userRepository, UserMapper userMapper) {
		super();
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}



	@Transactional
    public UserResponse createUser(UserRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists: " + req.getEmail());
        }
        User user = userMapper.toEntity(req);
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    // ─── GET ALL ──────────────────────────────────────────────────
    public List<UserResponse> getAllUser() {
        List<User> allUsers = userRepository.findAll();
        return allUsers.stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ─── GET BY ID ────────────────────────────────────────────────
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userMapper.toResponse(user);
    }

    // ─── UPDATE ───────────────────────────────────────────────────
    @Transactional
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userMapper.updateEntityFromRequest(request, user);
        User updatedUser = userRepository.save(user);
        return userMapper.toResponse(updatedUser);
    }

    // ─── DELETE (Soft Delete) ─────────────────────────────────────
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setStatus(UserStatus.DELETE);
        userRepository.save(user);
    }
	
	
	
	
}
