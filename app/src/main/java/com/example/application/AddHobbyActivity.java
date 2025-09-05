package com.example.application;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddHobbyActivity extends AppCompatActivity {
    private EditText etNombreHobby;
    private Spinner spinnerDificultad;
    private Button btnGuardar, btnCancelar;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_hobby);

        etNombreHobby = findViewById(R.id.etNombreHobby);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);
        dbHelper = new DatabaseHelper(this);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.dificultad_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapter);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombreHobby.getText().toString().trim();
                String dificultad = spinnerDificultad.getSelectedItem().toString();
                if (nombre.isEmpty()) {
                    Toast.makeText(AddHobbyActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (spinnerDificultad.getSelectedItemPosition() == 0) {
                    Toast.makeText(AddHobbyActivity.this, "Seleccione la dificultad", Toast.LENGTH_SHORT).show();
                    return;
                }
                Hobby hobby = new Hobby(nombre, dificultad);
                dbHelper.addHobby(hobby);
                Toast.makeText(AddHobbyActivity.this, "Hobby agregado", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}

