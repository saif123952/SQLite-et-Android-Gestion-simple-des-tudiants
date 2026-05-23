package com.example.lab15;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab15.models.Apprenti;
import com.example.lab15.operations.ApprentiDataManager;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText champNom;
    private EditText champPrenom;
    private Button btnEnregistrer;

    private EditText champIdRecherche;
    private Button btnLocaliser;
    private Button btnRetirer;
    private TextView zoneResultat;

    private ApprentiDataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataManager = new ApprentiDataManager(this);

        // Liaison des vues
        champNom = findViewById(R.id.input_nom);
        champPrenom = findViewById(R.id.input_prenom);
        btnEnregistrer = findViewById(R.id.action_valider);

        champIdRecherche = findViewById(R.id.input_id_recherche);
        btnLocaliser = findViewById(R.id.action_rechercher);
        btnRetirer = findViewById(R.id.action_supprimer);
        zoneResultat = findViewById(R.id.affichage_info);

        // Action d'ajout
        btnEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = champNom.getText().toString().trim();
                String prenom = champPrenom.getText().toString().trim();

                if (nom.isEmpty() || prenom.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                Apprenti nouvelApprenti = new Apprenti(nom, prenom);
                dataManager.enregistrer(nouvelApprenti);
                
                reinitialiserChamps();
                journaliserListe();

                Toast.makeText(MainActivity.this, "Apprenti sauvegardé !", Toast.LENGTH_SHORT).show();
            }
        });

        // Action de recherche
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idSaisi = champIdRecherche.getText().toString().trim();
                if (idSaisi.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Entrez un ID valide", Toast.LENGTH_SHORT).show();
                    return;
                }

                int id = Integer.parseInt(idSaisi);
                Apprenti trouvé = dataManager.chercherParCle(id);

                if (trouvé != null) {
                    zoneResultat.setText("Trouvé : " + trouvé.getNomFamille() + " " + trouvé.getPrenomUsuel());
                } else {
                    zoneResultat.setText("Aucun résultat");
                    Toast.makeText(MainActivity.this, "Identifiant inexistant", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Action de suppression
        btnRetirer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idSaisi = champIdRecherche.getText().toString().trim();
                if (idSaisi.isEmpty()) {
                    Toast.makeText(MainActivity.this, "ID requis pour suppression", Toast.LENGTH_SHORT).show();
                    return;
                }

                int id = Integer.parseInt(idSaisi);
                Apprenti aVerifier = dataManager.chercherParCle(id);

                if (aVerifier != null) {
                    dataManager.retirer(id);
                    zoneResultat.setText("Entrée supprimée");
                    Toast.makeText(MainActivity.this, "Suppression effectuée", Toast.LENGTH_SHORT).show();
                    journaliserListe();
                } else {
                    Toast.makeText(MainActivity.this, "Impossible de supprimer : ID inconnu", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void reinitialiserChamps() {
        champNom.setText("");
        champPrenom.setText("");
    }

    private void journaliserListe() {
        List<Apprenti> tous = dataManager.recupererTout();
        Log.i("APP_LOG", "--- Liste des Apprentis ---");
        for (Apprenti a : tous) {
            Log.i("APP_LOG", "ID: " + a.getIdUnique() + " | " + a.getNomFamille() + " " + a.getPrenomUsuel());
        }
    }
}
