package com.example.tp_2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity_reussi extends AppCompatActivity {

    TextView txtResultat;
    Button btnSms, btnRetour;
    double moyenne;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reussi);

        txtResultat = findViewById(R.id.txtResultat);
        btnSms = findViewById(R.id.btnSms);
        btnRetour = findViewById(R.id.btnRetour);

        moyenne = getIntent().getDoubleExtra("moyenne", 0);

        String message = "Félicitations ! Votre moyenne est : " + moyenne;
        txtResultat.setText(message);

        btnSms.setOnClickListener(v -> {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("sms:"));
            smsIntent.putExtra("sms_body", message);
            startActivity(smsIntent);
        });

        btnRetour.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.putExtra("moyenneRetour", moyenne);
            setResult(RESULT_OK, intent);
            finish();
        });
    }
}