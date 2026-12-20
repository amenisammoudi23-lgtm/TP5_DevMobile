package com.example.tpimc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.Locale;

public class ResultatActivity extends AppCompatActivity {

    TextView textIMC, textETAT;
    Button btnBack, btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);

        textIMC = findViewById(R.id.textIMC);
        textETAT = findViewById(R.id.textETAT);
        btnBack = findViewById(R.id.btnBack);
        btnCall = findViewById(R.id.btnCall);

        // Récupération des données envoyées par MainActivity
        String prenom = getIntent().getStringExtra("prenom");
        String civilite = getIntent().getStringExtra("civilite");
        double imc = getIntent().getDoubleExtra("imc", 0);

        textIMC.setText(civilite + " " + prenom + " votre IMC est : "
                + String.format(Locale.US, "%.2f", imc));

        // Interprétation selon l'OMS
        String etat;
        int couleur;
        if (imc < 18.5) {
            etat = "maigreur";
            couleur = R.color.colorOrange;
        } else if (imc < 25) {
            etat = "normal";
            couleur = R.color.colorGreen;
        } else if (imc < 30) {
            etat = "surpoids";
            couleur = R.color.colorOrange;
        } else {
            etat = "obésité";
            couleur = R.color.colorRed;
        }
        textETAT.setText(etat);
        textETAT.setTextColor(ContextCompat.getColor(this, couleur));

        // Activité 2 : bouton RETOUR
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();   // ferme l'activité et revient à MainActivity
            }
        });

        // Activité 3 : Intent implicite
        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:123"));
                startActivity(intent);
            }
        });
    }
}