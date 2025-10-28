package com.authSystem.Security;



import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class TokenBlacklistService {
    private Set<String> blacklist = ConcurrentHashMap.newKeySet();

    // Add token to blacklist
    public void blacklistToken(String token) {
        blacklist.add(token);
    }

    // Check if token is blacklisted
    public boolean isBlacklisted(String token) {
        return blacklist.contains(token);
    }
}
