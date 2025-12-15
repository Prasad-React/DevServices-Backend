package com.devEseed.utils;

import java.time.Duration;
import java.time.Instant;

import org.springframework.stereotype.Component;

@Component
public class TokenHolder {
    private volatile String token;
    private volatile Instant expiry;

    public void setToken(String token, Duration validFor) {
        this.token = token;
        this.expiry = Instant.now().plus(validFor);
    }

    public boolean isValid(String tokenToCheck) {
        return token != null
            && token.equals(tokenToCheck)
            && Instant.now().isBefore(expiry);
    }
    public Instant getExpiry() {
		return expiry;
	}

	public void setExpiry(Instant expiry) {
		this.expiry = expiry;
	}

	public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

