package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity2 extends AppCompatActivity {

    ImageButton[] tapas = new ImageButton[9];
    ImageButton[] imagenes = new ImageButton[9];

    TextView txtMensaje;
    Button salir;

    int posicionBomba;
    int posicionMedalla;

    boolean juegoTerminado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        txtMensaje = findViewById(R.id.txtMensaje);
        salir = findViewById(R.id.button3);

        // Imágenes ocultas
        imagenes[0] = findViewById(R.id.imageButton20);
        imagenes[1] = findViewById(R.id.imageButton22);
        imagenes[2] = findViewById(R.id.imageButton23);
        imagenes[3] = findViewById(R.id.imageButton24);
        imagenes[4] = findViewById(R.id.imageButton25);
        imagenes[5] = findViewById(R.id.imageButton26);
        imagenes[6] = findViewById(R.id.imageButton27);
        imagenes[7] = findViewById(R.id.imageButton28);
        imagenes[8] = findViewById(R.id.imageButton29);

        // Tapas con signo de interrogación
        tapas[0] = findViewById(R.id.imageButton31);
        tapas[1] = findViewById(R.id.imageButton32);
        tapas[2] = findViewById(R.id.imageButton33);
        tapas[3] = findViewById(R.id.imageButton34);
        tapas[4] = findViewById(R.id.imageButton35);
        tapas[5] = findViewById(R.id.imageButton36);
        tapas[6] = findViewById(R.id.imageButton37);
        tapas[7] = findViewById(R.id.imageButton38);
        tapas[8] = findViewById(R.id.imageButton39);

        generarJuego();

        for (int i = 0; i < tapas.length; i++) {

            int posicion = i;

            tapas[i].setOnClickListener(v -> descubrir(posicion));
        }

        salir.setOnClickListener(v -> finish());
    }

    private void generarJuego() {

        Random random = new Random();

        posicionBomba = random.nextInt(9);

        do {
            posicionMedalla = random.nextInt(9);
        } while (posicionMedalla == posicionBomba);

        for (int i = 0; i < imagenes.length; i++) {
            imagenes[i].setImageResource(R.drawable.money);
        }

        imagenes[posicionBomba].setImageResource(R.drawable.bomb);
        imagenes[posicionMedalla].setImageResource(R.drawable.medal);
    }

    private void descubrir(int posicion) {

        if (juegoTerminado)
            return;

        tapas[posicion].setVisibility(View.INVISIBLE);

        if (posicion == posicionBomba) {

            juegoTerminado = true;

            txtMensaje.setText("💣 ¡PERDISTE!");
            txtMensaje.setTextColor(Color.RED);
            txtMensaje.setTextSize(36);

            new Handler().postDelayed(() -> {
                reiniciarJuego();
            }, 2000);
        }

        else if (posicion == posicionMedalla) {

            juegoTerminado = true;

            txtMensaje.setText("🏆 ¡GANASTE!");
            txtMensaje.setTextColor(Color.rgb(255, 215, 0));
            txtMensaje.setTextSize(40);
        }

        else {

            txtMensaje.setText("💵 DINERO ENCONTRADO");
            txtMensaje.setTextColor(Color.GREEN);
            txtMensaje.setTextSize(28);
        }
    }

    private void reiniciarJuego() {

        Intent intent = getIntent();

        finish();

        startActivity(intent);
    }
}