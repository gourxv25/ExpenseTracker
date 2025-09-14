package com.gourav.ExpenseTracker.Repository;

import java.util.UUID;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gourav.ExpenseTracker.Domain.Entity.Category;
import com.gourav.ExpenseTracker.Domain.Entity.User;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByNameIgnoreCase(String name);
    List<Category> findByUserOrUserIsNull(User user);
    Optional<Category> findByIdAndUser(UUID categoryID, User user);
}
