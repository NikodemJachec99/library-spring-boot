package edu.bi.springdemo.service;

import edu.bi.springdemo.dto.LoginDTO;
import edu.bi.springdemo.entity.User;
import edu.bi.springdemo.exception.InvalidCredentialsException;
import edu.bi.springdemo.repository.UserRepository;
import edu.bi.springdemo.security.JwtTokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public LoginService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtTokenService jwtTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    public String login(LoginDTO loginDTO) {
        User user = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Incorrect username or password"));

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Incorrect username or password");
        }

        return jwtTokenService.generateToken(user.getUsername(), user.getRole().asAuthority());
    }
}
