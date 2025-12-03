package com.example.databindingyconfiguracionmultilenguaje;

import static android.provider.Settings.System.getString;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.recipefinderapp.R;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class RecipeViewModel extends ViewModel {

    private MutableLiveData<String> ingredients = new MutableLiveData<>();
    private MutableLiveData<String> recipe = new MutableLiveData<>();
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public RecipeViewModel() {
        recipe.setValue("");  // Inicializa vacío
    }

    // Getters para LiveData (observación)
    public MutableLiveData<String> getIngredients() { return ingredients; }
    public LiveData<String> getRecipe() { return recipe; }
    public LiveData<String> getErrorMessage() { return errorMessage; }

    // Método llamado desde el botón
    public void findRecipe() {
        String input = ingredients.getValue();
        if (input == null || input.trim().isEmpty()) {
            errorMessage.setValue("Ingresa al menos un ingrediente");  // Hardcode temporal para test  // Usa string resource para multilenguaje
            return;
        }

        String[] ingredArray = input.toLowerCase().split(",");
        Set<String> ingredSet = new HashSet<>();
        for (String ingred : ingredArray) {
            ingredSet.add(ingred.trim());
        }

        // Mapa de recetas predefinidas (sets de ingredientes -> receta)
        Map<Set<String>, String> recipes = new HashMap<>();
        recipes.put(new HashSet<>(Set.of("tomate", "lechuga", "pollo")),
                "Ensalada de Pollo\n\nIngredientes: Tomate, Lechuga, Pollo\nInstrucciones:\n1. Lava y corta la lechuga y tomate.\n2. Cocina el pollo a la plancha.\n3. Mezcla todo con aderezo.");
        recipes.put(new HashSet<>(Set.of("harina", "huevos", "leche")),
                "Panqueques\n\nIngredientes: Harina, Huevos, Leche\nInstrucciones:\n1. Mezcla los ingredientes en un bowl.\n2. Calienta una sartén.\n3. Cocina por ambos lados.");
        recipes.put(new HashSet<>(Set.of("pasta", "tomate", "albahaca")),
                "Pasta al Pesto\n\nIngredientes: Pasta, Tomate, Albahaca\nInstrucciones:\n1. Cocina la pasta.\n2. Mezcla tomate y albahaca.\n3. Sirve caliente.");

        // Busca la receta que coincida
        String foundRecipe = "No se encontró receta para esos ingredientes.";
        for (Map.Entry<Set<String>, String> entry : recipes.entrySet()) {
            if (ingredSet.containsAll(entry.getKey())) {
                foundRecipe = entry.getValue();
                break;
            }
        }

        recipe.setValue(foundRecipe);
        if (foundRecipe.startsWith("No se encontró")) {
            errorMessage.setValue(foundRecipe);
        }
    }

    public void clearError() {
        errorMessage.setValue(null);
    }
}