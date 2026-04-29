package com.ali.todos.service;

import com.ali.todos.request.RegisterRequest;

public interface AuthenticationService {
    void register(RegisterRequest request);
}
