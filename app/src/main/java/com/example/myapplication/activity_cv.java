package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ToggleButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class activity_cv extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_cv);

                // Initialize Views
                EditText inputName = findViewById(R.id.inputFullName);
                EditText inputEmail = findViewById(R.id.inputEmail);
                Spinner spinnerCountry = findViewById(R.id.spinnerCountry);
                Spinner spinnerDept = findViewById(R.id.spinnerDepartment);
                ToggleButton toggleAvailable = findViewById(R.id.toggleAvailable);
                Button btnSave = findViewById(R.id.btnSave);
                Button btnReset = findViewById(R.id.btnReset);
                Button btnShare = findViewById(R.id.btnShare);

                // Pre-fill with sample data (optional)
                inputName.setText("Dr. Sarwar");
                inputEmail.setText("sarwar@university.edu");

                // Spinner: Country selection listener
                spinnerCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                                String selected = parent.getItemAtPosition(position).toString();
                                Toast.makeText(activity_cv.this, "Country: " + selected, Toast.LENGTH_SHORT).show();
                        }
                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {}
                });

                // Spinner: Department selection listener
                spinnerDept.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                                String selected = parent.getItemAtPosition(position).toString();
                                Toast.makeText(activity_cv.this, "Department: " + selected, Toast.LENGTH_SHORT).show();
                        }
                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {}
                });

                // ToggleButton: Available status
                toggleAvailable.setOnCheckedChangeListener((buttonView, isChecked) -> {
                        if (isChecked) {
                                Toast.makeText(this, "✅ You are now visible to recruiters", Toast.LENGTH_SHORT).show();
                        } else {
                                Toast.makeText(this, "❌ You are hidden from recruiters", Toast.LENGTH_SHORT).show();
                        }
                });

                // Save Button: Validate & show confirmation
                btnSave.setOnClickListener(v -> {
                        String name = inputName.getText().toString().trim();
                        String email = inputEmail.getText().toString().trim();

                        if (name.isEmpty() || email.isEmpty()) {
                                Toast.makeText(this, "⚠️ Please fill all fields", Toast.LENGTH_SHORT).show();
                                return;
                        }
                        Toast.makeText(this, "✅ Profile saved: " + name, Toast.LENGTH_LONG).show();
                });

                // Reset Button: Clear inputs
                btnReset.setOnClickListener(v -> {
                        inputName.setText("");
                        inputEmail.setText("");
                        spinnerCountry.setSelection(0);
                        spinnerDept.setSelection(0);
                        toggleAvailable.setChecked(false);
                        Toast.makeText(this, "🔄 Form reset", Toast.LENGTH_SHORT).show();
                });

                // Share Button: Simulate sharing CV
                btnShare.setOnClickListener(v -> {
                        String name = inputName.getText().toString();
                        String dept = spinnerDept.getSelectedItem().toString();
                        Toast.makeText(this, "📤 Sharing CV for " + name + " (" + dept + ")", Toast.LENGTH_LONG).show();
                        // In real app: use Intent.ACTION_SEND to share via email/WhatsApp
                });
        }
}