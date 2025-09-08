package org.example.service;

import org.example.entity.User;
import org.example.dto.UserDTO;
import org.example.dto.UserUpdateDTO;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public UserDTO getUserDTO(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setBalance(user.getBalance());
        return dto;
    }

    public UserDTO updateUser(Long id,UserUpdateDTO userUpdateDTO) {
        // 1. 先查数据库，看看用户是否存在
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        // 2. 只更新 DTO 提供的字段
        if (userUpdateDTO.getUsername() != null) {
            user.setUsername(userUpdateDTO.getUsername());
        }
        if (userUpdateDTO.getEmail() != null) {
            user.setEmail(userUpdateDTO.getEmail());
        }

        // ⚠️ 不更新 password、balance 等敏感字段

        // 3. 保存更新后的实体
        User updated = userRepository.save(user); // Doesn't change original function relate to user database table

        // 4. 转成 DTO 再返回
        return new UserDTO(updated.getId(), updated.getUsername(), updated.getBalance());
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }
}

