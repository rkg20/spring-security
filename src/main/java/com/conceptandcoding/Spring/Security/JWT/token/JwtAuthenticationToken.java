package com.conceptandcoding.Spring.Security.JWT.token;

import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class JwtAuthenticationToken extends AbstractAuthenticationToken  {

    private final String token;


    public JwtAuthenticationToken(@Nullable Collection<? extends GrantedAuthority> arg0, String token) {
        super(arg0);
        this.token=token;
        setAuthenticated(false);


    }
    
    @Override
    public @Nullable Object getCredentials() {
        return token;
    }

    @Override
    public @Nullable Object getPrincipal() {
        return null;
    }

    public String getToken() {
        return token;
    }
    
}
