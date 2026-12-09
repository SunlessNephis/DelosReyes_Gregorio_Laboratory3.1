
package com.delosreyes.act3_appdev;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        TextView txtName = findViewById(R.id.txtName);
        TextView txtSummary = findViewById(R.id.txtSummary);

        SharedPreferences preferences =
                getSharedPreferences("UserAccount", MODE_PRIVATE);

        String name = preferences.getString("name", "Unknown");
        String address = preferences.getString("address", "Unknown");
        String email = preferences.getString("email", "Unknown");
        String contact = preferences.getString("contact", "Unknown");

        txtWelcome.setText("Welcome, " + name + "!");
        txtName.setText("Name: " + name);

        String summary = "ACCOUNT SUMMARY\n\n"
                + "Name: " + name + "\n"
                + "Address: " + address + "\n"
                + "Email: " + email + "\n"
                + "Contact: " + contact;

        txtSummary.setText(summary);
    }
}
