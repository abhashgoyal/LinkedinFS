package com.infy.contentms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.infy.contentms.entity.Engagement;
import com.infy.enums.ContentType;
import com.infy.enums.EngagementType;

@Repository
public interface EngagementRepository extends JpaRepository<Engagement, Long> {
    List<Engagement> findByContentIdAndContentType(Long contentId, ContentType contentType);
    Optional<Engagement> findByUserIdAndContentIdAndContentTypeAndType(
            Long userId, Long contentId, ContentType contentType, EngagementType type);
    List<Engagement> findByUserIdOrderByCreatedAtDesc(Long userId);
}
 