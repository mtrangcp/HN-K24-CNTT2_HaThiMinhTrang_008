package com.btvn.thuchanhrehack.repository;

import com.btvn.thuchanhrehack.model.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    Optional<MenuItem> findMenuItemById(Long id);

    @Query("SELECT m FROM MenuItem m WHERE " +
            "(:search IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(m.category) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<MenuItem> searchMenuItems(@Param("search") String search, Pageable pageable);
}
