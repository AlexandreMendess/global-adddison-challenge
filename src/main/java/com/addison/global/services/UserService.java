package com.addison.global.services;

import com.addison.global.dto.CredentialsDTO;
import com.addison.global.dto.TokenResponseDTO;
import com.addison.global.dto.UserIdDTO;
import com.addison.global.entities.Credentials;
import com.addison.global.entities.UserId;
import com.addison.global.repositories.CredentialsRepository;
import com.addison.global.repositories.UserIdRepository;
import org.antlr.v4.runtime.Token;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final CredentialsRepository credentialsRepository;
    private final UserIdRepository userIdRepository;

    public UserService(CredentialsRepository credentialsRepository, UserIdRepository userIdRepository) {
        this.credentialsRepository = credentialsRepository;
        this.userIdRepository = userIdRepository;
    }

    public Credentials setNewUser(CredentialsDTO credentialsDTO) {
        try {
            Credentials credentials = new Credentials();

            credentials.setUsername(credentialsDTO.getUsername());
            credentials.setPassword(credentialsDTO.getPassword());
            credentials.setDatetime(new java.sql.Timestamp(System.currentTimeMillis()));

            return credentialsRepository.save(credentials);
        } catch (Exception e) {
            System.err.println("Error saving user: " + e.getMessage());
            throw new RuntimeException("Database error: " + e.getMessage());
        }
    }

    public TokenResponseDTO getToken(String username, String password) {
        try {
            Credentials credentials = credentialsRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
            if(!credentials.getPassword().equals(password)) {
                throw new RuntimeException("Senhá fornecida inválida.");
            }
            String tokenGerado = credentials.getUsername() + credentials.getDatetime().toString();
            TokenResponseDTO response = new TokenResponseDTO();
            response.setMessage(tokenGerado);
            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
