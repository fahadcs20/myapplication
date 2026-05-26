package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle Window Insets (for edge-to-edge display)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Views
        EditText inputName = findViewById(R.id.inputName);
        EditText inputPhone = findViewById(R.id.inputPhone);
        Button btnProfile = findViewById(R.id.btnProfile);
        CheckBox cbActive = findViewById(R.id.cbActive);
        TextView txtStatus = findViewById(R.id.txtStatus);
        Button statusBtn = findViewById(R.id.statusBtn);
        Button btnResults = findViewById(R.id.btnResults);

        // ✅ NEW: CV Button Reference
        Button btnCV = findViewById(R.id.btnCV);

        // 1. Profile Button Logic (AlertDialog)
        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                String name = inputName.getText().toString();
                String phone = inputPhone.getText().toString();
                new AlertDialog.Builder(this)
                        .setTitle("Profile Information")
                        .setMessage("Name: " + name + "\nPhone: " + phone)
                        .setPositiveButton("OK", null)
                        .show();
            });
        }

        // 2. CheckBox Logic (Status Toggle)
        if (cbActive != null) {
            cbActive.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (txtStatus != null) {
                    if (isChecked) {
                        txtStatus.setText("Status: Active");
                    } else {
                        txtStatus.setText("Status: Inactive");
                    }
                }
            });
        }

        // 3. Status Button Logic (Toast)
        if (statusBtn != null) {
            statusBtn.setOnClickListener(v -> {
                Toast.makeText(this, "Status button clicked", Toast.LENGTH_SHORT).show();
            });
        }

        // 4. Navigation Logic (Open Result Activity)
        if (btnResults != null) {
            btnResults.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                startActivity(intent);
            });
        }

        // ✅ NEW: Navigation Logic (Open CV Activity)
        if (btnCV != null) {
            btnCV.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, activity_cv.class);
                startActivity(intent);
            });
        }
    }
}