package com.recipefy.dto;

import com.recipefy.enums.Difficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecipeResponse {
    private Long id;
    private String title;
    private String description;
    private Integer prepTimeMinutes;
    private Integer servings;
    private Difficulty difficulty;
    private String category;
    private List<String> ingredients;
    private String instructions;
    private LocalDateTime createdAt;
}
