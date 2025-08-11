package com.ws.example.blognewsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.ws.example.blognewsapp.MainActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText email, password;
    Button registerBtn;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        registerBtn = findViewById(R.id.registerBtn);
        auth = FirebaseAuth.getInstance();

        registerBtn.setOnClickListener(v -> {
            String mail = email.getText().toString();
            String pass = password.getText().toString();
            if (!mail.isEmpty() && !pass.isEmpty()) {
                auth.createUserWithEmailAndPassword(mail, pass).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        startActivity(new Intent(this, MainActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}