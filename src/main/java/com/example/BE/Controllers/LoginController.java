package com.example.BE.Controllers;

import com.example.BE.Models.Login;
import com.example.BE.Services.LoginServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Logins")
public class LoginController {
    private LoginServices loginServices;

    @Autowired
    public LoginController(LoginServices loginServices) {
        this.loginServices = loginServices;
    }

    @PostMapping("/insertLogin")
    public ResponseEntity<Login> insertLogin(@RequestBody Login login){
        Login login1 = loginServices.insertLogin(login);
        return new ResponseEntity<>(login1, HttpStatus.CREATED);
    }

    @GetMapping("/findLogins")
    public ResponseEntity<List<Login>> findLogin(){
        List<Login> logins = loginServices.selectAllLogins();
        return new ResponseEntity<>(logins,HttpStatus.ACCEPTED);
    }

//    @GetMapping("/findLoginById/{id}")
//    public ResponseEntity<Login> findLoginById(@PathVariable UUID id){
//        Login login = loginServices.findLoginByloginId(id);
//        return new ResponseEntity<>(login,HttpStatus.ACCEPTED);
//    }

    @PutMapping("/activate/{loginId}")
    public ResponseEntity<String> activate(@PathVariable UUID loginId){
        loginServices.Activate(loginId);
        return new ResponseEntity<>("ACTIVATED",HttpStatus.ACCEPTED);
    }

    @PutMapping("/DeActivate/{loginId}")
    public ResponseEntity<String> DeActivate(@PathVariable UUID loginId){
        loginServices.DeActivate(loginId);
        return new ResponseEntity<>("DEACTIVATED",HttpStatus.ACCEPTED);
    }

}
