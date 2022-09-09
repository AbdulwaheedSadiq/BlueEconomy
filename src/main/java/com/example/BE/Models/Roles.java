package com.example.BE.Models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_roles")
public class Roles {
    @Id
    @Column(name = "role_id")
    private long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "role_name")
    private ERole name;
}
