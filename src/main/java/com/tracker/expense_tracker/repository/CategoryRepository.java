package com.tracker.expense_tracker.repository;

import com.tracker.expense_tracker.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {

    boolean existsByName(String name);
}
