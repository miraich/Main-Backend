package com.andrey.mainbackend.service;

import com.andrey.mainbackend.model.AccessToken;
import com.andrey.mainbackend.model.AuthenticationResult;
import com.andrey.mainbackend.model.User;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.oauth2.jwt.Jwt;

public interface AuthManagementService {
    AuthenticationResult registerUser(User user, HttpServletResponse response);

    AuthenticationResult login(User user, HttpServletResponse response);

    void logout(String refreshToken, Jwt accessToken);

    AccessToken refresh(String refreshToken, HttpServletResponse response);
}
