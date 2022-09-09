package com.example.BE.Models;

import lombok.Builder;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


@Builder
@Entity
@Table(name = "user_login",uniqueConstraints = {
        @UniqueConstraint(columnNames = "login_username")
})
public class Login {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "login_id")
    private UUID loginId;
    @Column(name = "login_username")
    private String username;
    private String password;
    private String status;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "login_roles",
            joinColumns = @JoinColumn(name = "login_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Roles> roles = new HashSet<>();

    public Login(UUID loginId, String username, String password, String status, Set<Roles> roles) {
        this.loginId = loginId;
        this.username = username;
        this.password = password;
        this.status = status;
        this.roles = roles;
    }

    public Login() {
    }

    public UUID getLoginId() {
        return loginId;
    }

    public void setLoginId(UUID loginId) {
        this.loginId = loginId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Set<Roles> getRoles() {
        return roles;
    }

    public void setRoles(Set<Roles> roles) {
        this.roles = roles;
    }
}