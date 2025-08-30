package com.anushk.jwtexample.controllers;

import com.anushk.jwtexample.DTOs.LoginRequestDTO;
import com.anushk.jwtexample.DTOs.LoginResponseDTO;
import com.anushk.jwtexample.DTOs.RegisterReqeustDTO;
import com.anushk.jwtexample.DTOs.UserDetailRegisterRequestDTO;
import com.anushk.jwtexample.entities.User;
import com.anushk.jwtexample.entities.UserDetail;
import com.anushk.jwtexample.enums.Role;
import com.anushk.jwtexample.repositories.UserRepository;
import com.anushk.jwtexample.services.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService,
                          AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/")
    public String getMapper() {
        return  "Hello World";
    }

    @PostMapping("/register")
    @Transactional
    public ResponseEntity<?> register(@RequestBody RegisterReqeustDTO req) {
        if (req.getEmail() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "email and password are required"));
        }

        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already in use"));
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole() == null ? Role.USER : req.getRole());

        // Prevent 'detached entity passed to persist' by creating a fresh UserDetail (id=null)
        if (req.getUserDetailRegisterRequestDTO() != null) {
            UserDetailRegisterRequestDTO reqDetails = req.getUserDetailRegisterRequestDTO();
            UserDetail details = new UserDetail(reqDetails.getFirstName(), reqDetails.getLastName(), reqDetails.getGender(), reqDetails.getAddress(), reqDetails.getPinCode());
            user.setUserDetails(details);
        }

        User saved = userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "User registered", "id", saved.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginDto) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
            );

            User dbUser = userRepository.findByEmail(loginDto.getEmail()).orElseThrow();

            var claims = Map.<String,Object>of(
                    "id", dbUser.getId(),
                    "email", dbUser.getEmail(),
                    "role", dbUser.getRole().name()
            );

            String token = jwtService.generateToken(claims, dbUser.getEmail());

            LoginResponseDTO resp = new LoginResponseDTO(token, dbUser.getId(), dbUser.getEmail(), dbUser.getRole().name(), dbUser.getUserDetails());
            return ResponseEntity.ok(resp);
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body(Map.of("error","Invalid email or password"));
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(Map.of("error","Internal error", "details", ex.getMessage()));
        }
    }
}
