package com.example.candidate_service.feign;
import com.example.candidate_service.beam.UserView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "demo", url = "http://localhost:8090",  configuration = com.example.candidate_service.config.FeignClientConfig.class)
public interface UserClient {

    @GetMapping("/api/users/{id}")
    UserView getUserById(@PathVariable("id") Long id);
}