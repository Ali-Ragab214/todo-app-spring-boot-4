package com.ali.todos.entity;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class Authority implements GrantedAuthority {
    private  String authority;

    @Override
    public @Nullable String getAuthority() {
        return authority;
    }

}
