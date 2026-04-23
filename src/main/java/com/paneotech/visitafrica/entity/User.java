package com.paneotech.visitafrica.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    public enum Role { USER, OPERATOR, ADMIN }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Email @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    // ─── Constructors ──────────────────────────────────────────────────────
    public User() {}

    // ─── Getters & Setters ────────────────────────────────────────────────
    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }
    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }
    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }
    public String getPassword()          { return password; }
    public void setPassword(String p)    { this.password = p; }
    public Role getRole()                { return role; }
    public void setRole(Role role)       { this.role = role; }
    public String getAvatarUrl()         { return avatarUrl; }
    public void setAvatarUrl(String u)   { this.avatarUrl = u; }
    public LocalDateTime getCreatedAt()  { return createdAt; }
    public boolean isEnabled()           { return enabled; }
    public void setEnabled(boolean e)    { this.enabled = e; }
}
