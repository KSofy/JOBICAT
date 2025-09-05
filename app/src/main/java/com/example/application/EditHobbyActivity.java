package com.example.application;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class EditHobbyActivity extends AppCompatActivity {
    private EditText etNombreHobby;
    private Spinner spinnerDificultad;
    private Button btnGuardar, btnEliminar, btnCancelar;
    private DatabaseHelper dbHelper;
    private int hobbyId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_hobby);

        etNombreHobby = findViewById(R.id.etNombreHobby);
        spinnerDificultad = findViewById(R.id.spinnerDificultad);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnCancelar = findViewById(R.id.btnCancelar);
        dbHelper = new DatabaseHelper(this);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.dificultad_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDificultad.setAdapter(adapter);

        // Obtener datos del hobby
        hobbyId = getIntent().getIntExtra("id", -1);
        String nombre = getIntent().getStringExtra("nombre");
        String dificultad = getIntent().getStringExtra("dificultad");
        etNombreHobby.setText(nombre);
        if (dificultad != null) {
            int pos = adapter.getPosition(dificultad);
            spinnerDificultad.setSelection(pos);
        }

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nuevoNombre = etNombreHobby.getText().toString().trim();
                String nuevaDificultad = spinnerDificultad.getSelectedItem().toString();
                if (nuevoNombre.isEmpty()) {
                    Toast.makeText(EditHobbyActivity.this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (spinnerDificultad.getSelectedItemPosition() == 0) {
                    Toast.makeText(EditHobbyActivity.this, "Seleccione la dificultad", Toast.LENGTH_SHORT).show();
                    return;
                }
                Hobby hobby = new Hobby(hobbyId, nuevoNombre, nuevaDificultad);
                dbHelper.updateHobby(hobby);
                Toast.makeText(EditHobbyActivity.this, "Hobby actualizado", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(EditHobbyActivity.this)
                        .setTitle("Eliminar hobby")
                        .setMessage("¿Está seguro de que desea eliminar este hobby?")
                        .setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dbHelper.deleteHobby(hobbyId);
                                Toast.makeText(EditHobbyActivity.this, "Hobby eliminado", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}

