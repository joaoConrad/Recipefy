package com.recipefy.seed;

import com.recipefy.enums.Difficulty;
import com.recipefy.model.Recipe;
import com.recipefy.model.User;
import com.recipefy.repository.RecipeRepository;
import com.recipefy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedRecipes();
    }

    private void seedUsers() {
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .build();
            userRepository.save(admin);
            log.info("Usuario padrao criado -> username: admin | password: admin123");
        }
    }

    private void seedRecipes() {
        if (recipeRepository.count() >= 10) {
            return;
        }

        List<Recipe> recipes = List.of(
                Recipe.builder()
                        .title("Bolo de Cenoura com Cobertura de Chocolate")
                        .description("Bolo de cenoura fofinho com cobertura cremosa de chocolate.")
                        .prepTimeMinutes(60)
                        .servings(8)
                        .difficulty(Difficulty.FACIL)
                        .category("Sobremesa")
                        .ingredients(List.of("3 cenouras", "4 ovos", "2 xicaras de acucar", "1 xicara de oleo", "2 xicaras de farinha de trigo", "1 colher de fermento", "4 colheres de chocolate em po"))
                        .instructions("Bata as cenouras, os ovos e o oleo no liquidificador. Misture com o acucar e a farinha. Asse por 40 minutos a 180C. Prepare a cobertura derretendo o chocolate com manteiga e leite.")
                        .build(),
                Recipe.builder()
                        .title("Feijoada Simplificada")
                        .description("Versao rapida da tradicional feijoada brasileira.")
                        .prepTimeMinutes(120)
                        .servings(6)
                        .difficulty(Difficulty.MEDIA)
                        .category("Prato Principal")
                        .ingredients(List.of("500g feijao preto", "200g carne seca", "200g linguica calabresa", "1 cebola", "3 dentes de alho", "2 folhas de louro"))
                        .instructions("Cozinhe o feijao com o louro. Refogue a cebola e o alho, adicione as carnes e junte ao feijao. Cozinhe em fogo baixo por 1 hora.")
                        .build(),
                Recipe.builder()
                        .title("Salada Caesar com Frango Grelhado")
                        .description("Salada fresca com frango grelhado, croutons e molho caesar.")
                        .prepTimeMinutes(25)
                        .servings(2)
                        .difficulty(Difficulty.FACIL)
                        .category("Salada")
                        .ingredients(List.of("1 pe de alface romana", "1 peito de frango", "50g queijo parmesao", "1 xicara de croutons", "molho caesar"))
                        .instructions("Grelhe o frango temperado com sal e pimenta. Corte a alface, adicione os croutons, o queijo ralado e o frango fatiado. Regue com o molho.")
                        .build(),
                Recipe.builder()
                        .title("Risoto de Cogumelos")
                        .description("Risoto cremoso com mix de cogumelos frescos.")
                        .prepTimeMinutes(40)
                        .servings(4)
                        .difficulty(Difficulty.MEDIA)
                        .category("Prato Principal")
                        .ingredients(List.of("2 xicaras de arroz arborio", "300g cogumelos variados", "1 litro caldo de legumes", "1/2 xicara vinho branco", "1 cebola", "50g queijo parmesao"))
                        .instructions("Refogue a cebola, adicione o arroz e o vinho. Va adicionando o caldo aos poucos, mexendo sempre. Nos ultimos 5 minutos junte os cogumelos salteados e o queijo.")
                        .build(),
                Recipe.builder()
                        .title("Pao de Queijo Mineiro")
                        .description("Pao de queijo tradicional, crocante por fora e macio por dentro.")
                        .prepTimeMinutes(50)
                        .servings(20)
                        .difficulty(Difficulty.MEDIA)
                        .category("Lanche")
                        .ingredients(List.of("500g polvilho azedo", "250ml leite", "100ml oleo", "2 ovos", "300g queijo meia cura ralado", "1 colher de sal"))
                        .instructions("Ferva o leite com o oleo e escalde o polvilho. Deixe esfriar, adicione os ovos, o queijo e o sal. Sove ate ficar homogeneo. Modele bolinhas e asse a 180C por 25 minutos.")
                        .build(),
                Recipe.builder()
                        .title("Smoothie de Frutas Vermelhas")
                        .description("Bebida refrescante e nutritiva feita com frutas vermelhas e iogurte.")
                        .prepTimeMinutes(10)
                        .servings(2)
                        .difficulty(Difficulty.FACIL)
                        .category("Bebida")
                        .ingredients(List.of("1 xicara de morango", "1/2 xicara de mirtilo", "1 banana", "1 copo de iogurte natural", "mel a gosto"))
                        .instructions("Bata todos os ingredientes no liquidificador ate obter uma mistura homogenea. Sirva gelado.")
                        .build(),
                Recipe.builder()
                        .title("Lasanha a Bolonhesa")
                        .description("Lasanha classica com molho bolonhesa e queijo derretido.")
                        .prepTimeMinutes(90)
                        .servings(6)
                        .difficulty(Difficulty.DIFICIL)
                        .category("Prato Principal")
                        .ingredients(List.of("500g massa de lasanha", "500g carne moida", "molho de tomate", "500g mussarela", "300ml molho bechamel", "queijo parmesao"))
                        .instructions("Prepare o molho bolonhesa refogando a carne com o molho de tomate. Monte camadas alternando massa, bolonhesa, bechamel e queijo. Asse por 40 minutos a 200C.")
                        .build(),
                Recipe.builder()
                        .title("Torta de Limao")
                        .description("Torta refrescante com base crocante e recheio de limao.")
                        .prepTimeMinutes(45)
                        .servings(8)
                        .difficulty(Difficulty.MEDIA)
                        .category("Sobremesa")
                        .ingredients(List.of("200g biscoito maisena", "100g manteiga", "2 latas leite condensado", "1 xicara suco de limao", "creme de leite", "raspas de limao"))
                        .instructions("Triture o biscoito com a manteiga e forre o fundo de uma forma. Misture o leite condensado com o suco de limao e o creme de leite, despeje sobre a base. Leve a geladeira por 3 horas.")
                        .build(),
                Recipe.builder()
                        .title("Sopa de Abobora com Gengibre")
                        .description("Sopa cremosa e reconfortante com toque de gengibre.")
                        .prepTimeMinutes(35)
                        .servings(4)
                        .difficulty(Difficulty.FACIL)
                        .category("Sopa")
                        .ingredients(List.of("1 abobora media", "1 cebola", "1 pedaco de gengibre", "1 litro caldo de legumes", "creme de leite a gosto"))
                        .instructions("Refogue a cebola e o gengibre, adicione a abobora em cubos e o caldo. Cozinhe ate a abobora amolecer e bata no liquidificador ate ficar cremoso.")
                        .build(),
                Recipe.builder()
                        .title("Tapioca com Queijo e Presunto")
                        .description("Tapioca simples e rapida, recheada com queijo e presunto.")
                        .prepTimeMinutes(10)
                        .servings(1)
                        .difficulty(Difficulty.FACIL)
                        .category("Lanche")
                        .ingredients(List.of("4 colheres de goma de tapioca", "2 fatias de queijo", "2 fatias de presunto"))
                        .instructions("Espalhe a goma de tapioca em uma frigideira quente. Quando firmar, vire, adicione o recheio e dobre ao meio.")
                        .build()
        );

        recipeRepository.saveAll(recipes);
        log.info("{} receitas inseridas via seed", recipes.size());
    }
}
