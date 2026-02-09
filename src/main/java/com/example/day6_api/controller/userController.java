package com.example.day6_api.controller;

import com.example.day6_api.model.userModel;
import com.example.day6_api.service.userService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userController{
    private final userService service;
    public userController(userService service) {
        this.service = service;
    }

    //create
    @PostMapping("/createRequest")
    public userModel addRequest(@RequestBody userModel userRequest){
        return service.createRequest(userRequest);
    }

}
