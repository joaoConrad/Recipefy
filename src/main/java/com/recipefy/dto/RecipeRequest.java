package com.recipefy.dto;

import com.recipefy.enums.Difficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecipeRequest {

    @NotBlank(message = "O titulo e obrigatorio")
    @Size(min = 3, max = 150, message = "O titulo deve ter entre 3 e 150 caracteres")
    private String title;

    @NotBlank(message = "A descricao e obrigatoria")
    @Size(min = 10, max = 1000, message = "A descricao deve ter entre 10 e 1000 caracteres")
    private String description;

    @NotNull(message = "O tempo de preparo e obrigatorio")
    @Positive(message = "O tempo de preparo deve ser maior que zero")
    private Integer prepTimeMinutes;

    @NotNull(message = "O numero de porcoes e obrigatorio")
    @Positive(message = "O numero de porcoes deve ser maior que zero")
    private Integer servings;

    @NotNull(message = "A dificuldade e obrigatoria (FACIL, MEDIA ou DIFICIL)")
    private Difficulty difficulty;

    @NotBlank(message = "A categoria e obrigatoria")
    @Size(min = 2, max = 60, message = "A categoria deve ter entre 2 e 60 caracteres")
    private String category;

    @NotEmpty(message = "A receita deve conter pelo menos um ingrediente")
    private List<@NotBlank(message = "Ingrediente nao pode ser vazio") String> ingredients;

    @NotBlank(message = "O modo de preparo e obrigatorio")
    private String instructions;
}
