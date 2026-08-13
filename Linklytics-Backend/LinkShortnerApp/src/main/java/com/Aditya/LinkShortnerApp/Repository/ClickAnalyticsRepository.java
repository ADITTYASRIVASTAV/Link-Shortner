package com.Aditya.LinkShortnerApp.Repository;

import com.Aditya.LinkShortnerApp.Entity.ClickAnalyticsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClickAnalyticsRepository  extends JpaRepository<ClickAnalyticsEntity , Long>
{
    List<ClickAnalyticsEntity> findByUrlEntityId(Long urlId);
}
