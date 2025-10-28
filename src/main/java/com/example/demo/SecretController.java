package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecretController {

    private final KeyVaultService keyVaultService;

    public SecretController(KeyVaultService keyVaultService) {
        this.keyVaultService = keyVaultService;
    }

    @GetMapping("/secret")
    public String getSecret() {
        String secretValue = keyVaultService.getSecret("testSecret");
        return "Fetched secret from Key Vault is: " + secretValue;
    }
}
