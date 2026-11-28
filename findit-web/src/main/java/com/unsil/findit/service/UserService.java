package com.unsil.findit.service;

import com.unsil.findit.dto.RegisterRequest;
import com.unsil.findit.model.entity.Member;

public interface UserService {
    Member register(RegisterRequest request);
}
