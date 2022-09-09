package com.example.BE.Services;

import com.example.BE.Models.Login;
import com.example.BE.Repos.LoginRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class LoginServices {
    private LoginRepos loginRepos;

    @Autowired
    public LoginServices(LoginRepos loginRepos) {
        this.loginRepos = loginRepos;
    }

    public Login insertLogin(Login login){
        return loginRepos.save(login);
    }

    public List<Login> selectAllLogins(){
        return loginRepos.findAll();
    }

//    public Login findLoginByloginId(UUID id){
//        return loginRepos.findLoginByloginId(id).orElseThrow(()-> new findLoginByloginIdIdNotFoundException("The Login Information are not found"));
//    }

    @Transactional
    public String Activate(UUID loginId){

                loginRepos.Activate(loginId);

        return "ACTIVATED";
    }

    @Transactional
    public void DeActivate(UUID loginId){

        loginRepos.DeActivate(loginId);
    }

    @Transactional
    public Login UpdateLogin(Login login){
        return loginRepos.save(login);
    }

    public void deleteLoginByloginId(UUID id){
        loginRepos.deleteLoginByloginId(id);
    }
}
