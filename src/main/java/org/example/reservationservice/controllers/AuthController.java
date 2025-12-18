package org.example.reservationservice.controllers;

import jakarta.validation.Valid;
import org.example.reservationservice.dto.JwtResponse;
import org.example.reservationservice.dto.LoginRequest;
import org.example.reservationservice.dto.RegisterRequest;
import org.example.reservationservice.entities.Client;
import org.example.reservationservice.entities.Role;
import org.example.reservationservice.repositories.ClientRepository;
import org.example.reservationservice.security.jwt.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Client client = clientRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(new JwtResponse(
                jwt,
                client.getIdClient(),
                client.getUsername(),
                client.getEmail(),
                client.getRole().name()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        // Vérifier si username existe déjà
        if (clientRepository.existsByUsername(registerRequest.getUsername())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Error: Username is already taken!"));
        }

        // Vérifier si email existe déjà
        if (clientRepository.existsByEmail(registerRequest.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Error: Email is already in use!"));
        }

        // Créer le nouveau client
        Client client = new Client();
        client.setUsername(registerRequest.getUsername());
        client.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        client.setNom(registerRequest.getNom());
        client.setEmail(registerRequest.getEmail());
        client.setTelephone(registerRequest.getTelephone());
        client.setRole(Role.ROLE_USER);
        client.setEnabled(true);

        clientRepository.save(client);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "User registered successfully!"));
    }
}