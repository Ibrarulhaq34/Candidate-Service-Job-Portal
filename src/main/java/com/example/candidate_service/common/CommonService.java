package com.example.candidate_service.common;

import com.example.candidate_service.beam.UserView;
import com.example.candidate_service.feign.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommonService {

    @Autowired
    private UserClient userClient;

    public UserView fetchUserById(Long userId) {
        return userClient.getUserById(userId);

    }
}
