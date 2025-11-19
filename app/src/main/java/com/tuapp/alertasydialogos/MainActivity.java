package com.tuapp.alertasydialogos;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnToast, btnToastLargo, btnAlerta1, btnAlertaBotones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnToast = findViewById(R.id.btnToast);
        btnToastLargo = findViewById(R.id.btnToastLargo);
        btnAlerta1 = findViewById(R.id.btnAlerta1);
        btnAlertaBotones = findViewById(R.id.btnAlertaBotones);

        // Toast corto
        btnToast.setOnClickListener(v ->
                Toast.makeText(this, "Mensaje corto", Toast.LENGTH_SHORT).show()
        );

        // Toast largo
        btnToastLargo.setOnClickListener(v ->
                Toast.makeText(this, "Mensaje largo", Toast.LENGTH_LONG).show()
        );

        // Alerta 1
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
    }
}
