package com.example._19_ty_dine_spring_jwt_practice.service.impl;

import com.example._19_ty_dine_spring_jwt_practice.model.entity.AppUser;
import com.example._19_ty_dine_spring_jwt_practice.model.request.AppUserRequest;
import com.example._19_ty_dine_spring_jwt_practice.repository.AppUserRepository;
import com.example._19_ty_dine_spring_jwt_practice.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return appUserRepository.getUserByEmail(email);
    }

    @Override
    public AppUser register(AppUserRequest request) {
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        AppUser appUser = appUserRepository.register(request);
        for(String role : request.getRoles()) {
            if (role.equalsIgnoreCase("ROLE_ADMIN")) {
                appUserRepository.insertUserAndRole(appUser.getUserId(), 1L);
            }
            if (role.equalsIgnoreCase("ROLE_USER")) {
                appUserRepository.insertUserAndRole(appUser.getUserId(), 2L);
            }
        }
        return appUser;
    }
}