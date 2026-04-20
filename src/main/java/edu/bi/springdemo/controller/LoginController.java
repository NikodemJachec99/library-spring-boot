package edu.bi.springdemo.controller;

import edu.bi.springdemo.dto.LoginDTO;
import edu.bi.springdemo.dto.TokenResponseDTO;
import edu.bi.springdemo.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public TokenResponseDTO login(@Valid @RequestBody LoginDTO loginDTO) {
        return new TokenResponseDTO(loginService.login(loginDTO));
    }

    @GetMapping("/test")
    public String test() {
        return "test";
    }
}
