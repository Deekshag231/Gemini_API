package com.example.day6_api.service;

import com.example.day6_api.model.userModel;
import com.example.day6_api.repository.userRepository;
import org.springframework.stereotype.Service;

@Service
public class userService {
    private  userRepository repository;

    public userService(userRepository repository) {
        this.repository = repository;
    }

    //create
    public userModel createRequest(userModel user){
        user.setResponse(null);
        userModel save=repository.save(user);
        String hardCoded="This is a hardcoded response";
        save.setResponse(hardCoded);

        //save updated object
        userModel  finals=repository.save(save);
        return finals;
    }

}
