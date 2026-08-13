package com.Aditya.LinkShortnerApp.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "click_analytics")
public class ClickAnalyticsEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Url_id" , nullable = false)
    private UrlEntity urlEntity;

    private String ipAddress;
    private String referrer;
    private String device;
    private String browser;

    @Column(name = "Created_AT" , updatable = false)
    @CreationTimestamp
    private LocalDateTime CreatedAT;
}
