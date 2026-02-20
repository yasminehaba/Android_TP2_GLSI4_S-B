package com.example.tp_2;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

  EditText note1, note2, note3;
  Button btnCalculer;
  ActivityResultLauncher<Intent> launcher;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    note1 = findViewById(R.id.editNote1);
    note2 = findViewById(R.id.editNote2);
    note3 = findViewById(R.id.editNote3);
    btnCalculer = findViewById(R.id.btnCalculer);

    launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
              if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                double moyenneRetour =
                        result.getData().getDoubleExtra("moyenne", 0);

                Toast.makeText(this,
                        "Moyenne reçue: " + moyenneRetour,
                        Toast.LENGTH_LONG).show();
              }
            }
    );

    btnCalculer.setOnClickListener(v -> calculerMoyenne());
  }

  private void calculerMoyenne() {

    String n1 = note1.getText().toString();
    String n2 = note2.getText().toString();
    String n3 = note3.getText().toString();

    if (n1.isEmpty() || n2.isEmpty() || n3.isEmpty()) {
      new AlertDialog.Builder(this)
              .setTitle("Erreur")
              .setMessage("Veuillez saisir toutes les notes !")
              .setPositiveButton("OK", null)
              .show();
      return;
    }

    double d1 = Double.parseDouble(n1);
    double d2 = Double.parseDouble(n2);
    double d3 = Double.parseDouble(n3);

    int c1 = 3;
    int c2 = 2;
    int c3 = 3;

    double moyenne = ((d1 * c1) + (d2 * c2) + (d3 * c3)) / (c1 + c2 + c3);

    Intent intent;
    if (moyenne >= 10) {
      intent = new Intent(this, Activity_reussi.class);
    } else {
      intent = new Intent(this, Activity_echec.class);
    }

    intent.putExtra("moyenne", moyenne);
    launcher.launch(intent);
  }
}