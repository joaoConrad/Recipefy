package com.recipefy.service;

import com.recipefy.dto.RecipeRequest;
import com.recipefy.dto.RecipeResponse;
import com.recipefy.model.Recipe;
import com.recipefy.exception.ResourceNotFoundException;
import com.recipefy.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;

    @Transactional(readOnly = true)
    public Page<RecipeResponse> findAll(Pageable pageable) {
        return recipeRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public RecipeResponse findById(Long id) {
        Recipe recipe = getRecipeOrThrow(id);
        return toResponse(recipe);
    }


    @Transactional(readOnly = true)
    public Page<RecipeResponse> search(String category, String ingredient, Integer maxPrepTime, Pageable pageable) {
        return recipeRepository
                .search(category, ingredient, maxPrepTime, pageable)
                .map(this::toResponse);
    }

    @Transactional
    public RecipeResponse create(RecipeRequest request) {
        Recipe recipe = Recipe.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .prepTimeMinutes(request.getPrepTimeMinutes())
                .servings(request.getServings())
                .difficulty(request.getDifficulty())
                .category(request.getCategory())
                .ingredients(request.getIngredients())
                .instructions(request.getInstructions())
                .build();

        return toResponse(recipeRepository.save(recipe));
    }

    @Transactional
    public RecipeResponse update(Long id, RecipeRequest request) {
        Recipe recipe = getRecipeOrThrow(id);

        recipe.setTitle(request.getTitle());
        recipe.setDescription(request.getDescription());
        recipe.setPrepTimeMinutes(request.getPrepTimeMinutes());
        recipe.setServings(request.getServings());
        recipe.setDifficulty(request.getDifficulty());
        recipe.setCategory(request.getCategory());
        recipe.setIngredients(request.getIngredients());
        recipe.setInstructions(request.getInstructions());

        return toResponse(recipeRepository.save(recipe));
    }

    @Transactional
    public void delete(Long id) {
        Recipe recipe = getRecipeOrThrow(id);
        recipeRepository.delete(recipe);
    }

    private Recipe getRecipeOrThrow(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Receita nao encontrada com id: " + id));
    }

    private RecipeResponse toResponse(Recipe recipe) {
        return RecipeResponse.builder()
                .id(recipe.getId())
                .title(recipe.getTitle())
                .description(recipe.getDescription())
                .prepTimeMinutes(recipe.getPrepTimeMinutes())
                .servings(recipe.getServings())
                .difficulty(recipe.getDifficulty())
                .category(recipe.getCategory())
                .ingredients(recipe.getIngredients())
                .instructions(recipe.getInstructions())
                .createdAt(recipe.getCreatedAt())
                .build();
    }
}
