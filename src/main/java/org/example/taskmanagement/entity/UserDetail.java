package org.example.taskmanagement.entity;


import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class UserDetail extends User {
    private UUID id;
    private String email;
    private String role;

    public UserDetail(UUID id , String email , String role , String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public UserDetail(UUID id , String email , String role , String username, String password) {
        this(id , email , role , username, password, new ArrayList<>());
    }

    @Override
    public Collection<GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role));
    }


}
