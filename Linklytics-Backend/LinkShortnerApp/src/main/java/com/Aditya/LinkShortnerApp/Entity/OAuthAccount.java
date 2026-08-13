package com.Aditya.LinkShortnerApp.Entity;

import com.Aditya.LinkShortnerApp.Enums.OAuthProvider;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Oauth_Account")
public class OAuthAccount
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OAuthProvider provider; // GOOGLE, GITHUB

    @Column(name = "provider_id", nullable = false)
    private String providerId;
    private String email;
    private String name;

}
