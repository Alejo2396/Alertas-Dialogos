package com.tuapp.alertasydialogos;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnToast, btnToastLargo, btnAlerta1, btnAlertaBotones, btnOpenLesson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular botones con el layout
        btnToast = findViewById(R.id.btnToast);
        btnToastLargo = findViewById(R.id.btnToastLargo);
        btnAlerta1 = findViewById(R.id.btnAlerta1);
        btnAlertaBotones = findViewById(R.id.btnAlertaBotones);
        btnOpenLesson = findViewById(R.id.btnOpenLesson);

        // Toast corto
        btnToast.setOnClickListener(v ->
                Toast.makeText(this, "Mensaje corto", Toast.LENGTH_SHORT).show()
        );

        // Toast largo
        btnToastLargo.setOnClickListener(v ->
                Toast.makeText(this, "Mensaje largo", Toast.LENGTH_LONG).show()
        );

        // Alerta simple
        btnAlerta1.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Alerta Simple");
            builder.setMessage("Este es un mensaje de alerta");
            builder.setPositiveButton("OK", null);
            builder.show();
        });

        // Alerta con botones
        btnAlertaBotones.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Confirmación");
            builder.setMessage("¿Desea continuar?");
            builder.setPositiveButton("Sí", (dialog, which) ->
                    Toast.makeText(this, "Seleccionó Sí", Toast.LENGTH_SHORT).show());
            builder.setNegativeButton("No", (dialog, which) ->
                    Toast.makeText(this, "Seleccionó No", Toast.LENGTH_SHORT).show());
            builder.show();
        });

        // Botón abrir LessonActivity
        btnOpenLesson.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LessonActivity.class);
            startActivity(intent);
        });
    }
}
