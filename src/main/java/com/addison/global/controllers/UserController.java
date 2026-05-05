package com.addison.global.controllers;

import com.addison.global.dto.CredentialsDTO;
import com.addison.global.dto.TokenResponseDTO;
import com.addison.global.entities.Credentials;
import com.addison.global.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/createUser")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> setNewUser(@RequestBody CredentialsDTO credentialsDTO) {
        try {
            if(credentialsDTO != null) {
                Credentials newUser = userService.setNewUser(credentialsDTO);

                return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
            }

            return ResponseEntity.badRequest().body("Username and password are required.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/getToken")
    public ResponseEntity<?> getToken(@RequestBody CredentialsDTO credentialsDTO) {
        try {
            if(credentialsDTO != null) {
                if (credentialsDTO.getUsername() == null || credentialsDTO.getPassword() == null) {
                    return ResponseEntity.badRequest().body("Username e password são obrigatórios para consulta.");
                }

                 TokenResponseDTO tokenResponse = userService.getToken(
                        credentialsDTO.getUsername(),
                        credentialsDTO.getPassword()
                );

                return ResponseEntity.ok(tokenResponse);
            }
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erro interno: " + e.getMessage());
        }
        return null;
    }
}
