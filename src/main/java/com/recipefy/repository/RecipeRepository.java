package com.recipefy.repository;

import com.recipefy.model.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    @Query("""
        SELECT DISTINCT r FROM Recipe r LEFT JOIN r.ingredients i
        WHERE (:category IS NULL OR LOWER(r.category) LIKE LOWER(CONCAT('%', :category, '%')))
          AND (:ingredient IS NULL OR LOWER(i) LIKE LOWER(CONCAT('%', :ingredient, '%')))
          AND (:maxPrepTime IS NULL OR r.prepTimeMinutes <= :maxPrepTime)
        """)
    Page<Recipe> search(@Param("category") String category,
                        @Param("ingredient") String ingredient,
                        @Param("maxPrepTime") Integer maxPrepTime,
                        Pageable pageable);
}