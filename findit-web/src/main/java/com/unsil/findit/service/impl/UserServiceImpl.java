package com.unsil.findit.service.impl;

import com.unsil.findit.dto.RegisterRequest;
import com.unsil.findit.exception.ValidationException;
import com.unsil.findit.model.entity.Member;
import com.unsil.findit.repository.UserRepository;
import com.unsil.findit.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Member register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ValidationException("Email sudah terdaftar");
        }
        Member member = new Member(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getPhoneNumber()
        );
        return (Member) userRepository.save(member);
    }
}
