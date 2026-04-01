package com.example._19_ty_dine_spring_jwt_practice.service;

import com.example._19_ty_dine_spring_jwt_practice.model.entity.AppUser;
import com.example._19_ty_dine_spring_jwt_practice.model.request.AppUserRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AppUserService extends UserDetailsService {
    AppUser register(AppUserRequest request);
}
