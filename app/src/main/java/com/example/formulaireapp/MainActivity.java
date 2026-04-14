package com.exemple.formulaireapp;  // Vérifie que ton package est correct

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nom, email, phone, adresse, ville;
    private Button btnEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison des vues
        nom = findViewById(R.id.nom);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        adresse = findViewById(R.id.adresse);
        ville = findViewById(R.id.ville);
        btnEnvoyer = findViewById(R.id.btnEnvoyer);

        // Bouton Envoyer
        btnEnvoyer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sNom = nom.getText().toString().trim();
                String sEmail = email.getText().toString().trim();
                String sPhone = phone.getText().toString().trim();
                String sAdresse = adresse.getText().toString().trim();
                String sVille = ville.getText().toString().trim();

                // Validation
                if (sNom.isEmpty() || sEmail.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Nom et Email sont obligatoires.",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Intent vers Screen2Activity
                Intent i = new Intent(MainActivity.this, Screen2Activity.class);
                i.putExtra("nom", sNom);
                i.putExtra("email", sEmail);
                i.putExtra("phone", sPhone);
                i.putExtra("adresse", sAdresse);
                i.putExtra("ville", sVille);
                startActivity(i);
            }
        });
    }
}