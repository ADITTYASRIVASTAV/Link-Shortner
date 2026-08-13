package com.Aditya.LinkShortnerApp.Entity;

import com.Aditya.LinkShortnerApp.Enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Users")
public class UserEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
    @Column(nullable = false)
     private String Username;
    @Column(nullable = false , unique = true)
     private String email;
     private String password;

     @Enumerated(EnumType.STRING)
     @Column(nullable = false)
     private Role role = Role.USER;

     @CreationTimestamp
     @Column(name = "Created_At" , updatable = false)
     private LocalDateTime createdAt;


}
