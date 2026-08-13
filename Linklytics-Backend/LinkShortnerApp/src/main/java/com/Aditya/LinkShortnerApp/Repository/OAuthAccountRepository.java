package com.Aditya.LinkShortnerApp.Repository;

import com.Aditya.LinkShortnerApp.Entity.OAuthAccount;
import com.Aditya.LinkShortnerApp.Enums.OAuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OAuthAccountRepository extends JpaRepository<OAuthAccount, Long> {
    Optional<OAuthAccount> findByProviderAndProviderId(OAuthProvider provider, String providerId);
}
