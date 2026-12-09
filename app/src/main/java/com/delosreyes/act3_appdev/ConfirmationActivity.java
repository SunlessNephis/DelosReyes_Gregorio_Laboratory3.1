package com.delosreyes.act3_appdev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_confirmation);

        TextView txtConfirmation = findViewById(R.id.txtConfirmation);
        TextView txtName = findViewById(R.id.txtName);
        TextView txtSummary = findViewById(R.id.txtSummary);

        String receivedName = getIntent().getStringExtra("name");
        String name = receivedName == null ? "Unknown" : receivedName;
        String receivedEmail = getIntent().getStringExtra("email");
        String email = receivedEmail == null ? "Unknown" : receivedName;

        txtConfirmation.setText("Registration complete");
        txtName.setText(name);
        String summary = "Registration complete: \n"
                + "Name: " + name + "\n"
                + "Email: " + email + "\n";
        txtSummary.setText(summary);


        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(share, "Share summary"));
        });

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(this, MainActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(home);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}