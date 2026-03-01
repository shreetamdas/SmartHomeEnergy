package com.LoginRegister.example.LoginRegisterServer.service;

import com.LoginRegister.example.LoginRegisterServer.entity.Users;

import com.LoginRegister.example.LoginRegisterServer.repository.UsersRepo;
import com.LoginRegister.example.LoginRegisterServer.requests.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService{

    @Autowired
    UsersRepo usersRepo;

    public Users addUser(Users user){

        return usersRepo.save(user);

    }

    public Boolean loginUser(LoginRequest loginRequest){

       Optional<Users> user = usersRepo.findById(loginRequest.getUserId());
        if(user == null) {
            return false;
        }

        Users user1 = user.get();

        if(!user1.getPassword().equals(loginRequest.getPassword())){
            return false;
        }
        return true;
    }
}
