package com.example.databindingyconfiguracionmultilenguaje;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.Observer;

import com.example.recipefinderapp.R;

public class MainActivity extends AppCompatActivity {

    private RecipeViewModel viewModel;
    private EditText etIngredients;
    private Button btnFindRecipe;
    private TextView tvRecipe;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etIngredients = findViewById(R.id.etIngredients);
        btnFindRecipe = findViewById(R.id.btnFindRecipe);
        tvRecipe = findViewById(R.id.tvRecipe);

        viewModel = new ViewModelProvider(this).get(RecipeViewModel.class);

        // Configura el listener del botón
        btnFindRecipe.setOnClickListener(v -> {
            String input = etIngredients.getText().toString();
            viewModel.getIngredients().setValue(input);
            viewModel.findRecipe();
        });

        // Observa la receta para actualizar el TextView
        viewModel.getRecipe().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String recipeText) {
                tvRecipe.setText(recipeText);
            }
        });

        // Observa si hay error para mostrar Toast
        viewModel.getErrorMessage().observe(this, message -> {
            if (message != null) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                viewModel.clearError();
            }
        });
    }
}