package com.example.tpimc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPrenom, etPoids, etTaille;
    RadioButton rbHomme, rbFemme;
    Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String prenom = etPrenom.getText().toString().trim();
                String poidsStr = etPoids.getText().toString().trim().replace(',', '.');
                String tailleStr = etTaille.getText().toString().trim().replace(',', '.');

                if (prenom.isEmpty() || poidsStr.isEmpty() || tailleStr.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                double poids = Double.parseDouble(poidsStr);
                double taille = Double.parseDouble(tailleStr);
                if (taille <= 0) {
                    Toast.makeText(MainActivity.this,
                            "Taille invalide", Toast.LENGTH_SHORT).show();
                    return;
                }

                double imc = poids / (taille * taille);
                String civilite = rbFemme.isChecked() ? "Madame" : "Monsieur";

                // Intent explicite : on nomme la classe de destination
                Intent intent = new Intent(MainActivity.this, ResultatActivity.class);
                intent.putExtra("prenom", prenom);
                intent.putExtra("civilite", civilite);
                intent.putExtra("imc", imc);
                startActivity(intent);
            }
        });
    }
}