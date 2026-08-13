package com.Aditya.LinkShortnerApp.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "URL")
public class UrlEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "Original_url" , nullable = false , length = 2048)
    private String OriginalUrl;
    @Column(name = "Short_url" , nullable = false , length = 50)
    private String shorterUrl;
    @Column(name = "Created_AT" , updatable = false)
    @CreationTimestamp
    private LocalDateTime CreatedAT;
    @Column(name = "ExpireAT")
    private LocalDateTime expireAT;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "User_id" , nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "urlEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ClickAnalyticsEntity> ClickEvent;

    @Column(name = "Click_Count" , nullable = false)
    private int ClickCount=0;

}
