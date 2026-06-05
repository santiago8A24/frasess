package com.example.frasess;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tvFrase;
    Button btnGenerar;

    String[] frases = {
            "El éxito es la suma de pequeños esfuerzos repetidos cada día.",
            "Nunca es tarde para comenzar de nuevo.",
            "Confía en ti mismo y todo será posible.",
            "Cada día es una nueva oportunidad.",
            "Los sueños no funcionan a menos que tú trabajes por ellos.",
            "El fracaso es una oportunidad para empezar de nuevo con más experiencia.",
            "Haz hoy lo que tu futuro te agradecerá.",
            "La disciplina vence al talento cuando el talento no se disciplina.",
            "No te rindas, los grandes logros toman tiempo.",
            "Tu única limitación eres tú mismo."
    };

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvFrase = findViewById(R.id.tvFrase);
        btnGenerar = findViewById(R.id.btnGenerar);

        btnGenerar.setOnClickListener(v -> {
            int indice = random.nextInt(frases.length);
            tvFrase.setText(frases[indice]);
        });
    }
}