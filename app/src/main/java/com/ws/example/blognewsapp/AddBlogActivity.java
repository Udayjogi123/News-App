package com.ws.example.blognewsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public class AddBlogActivity extends AppCompatActivity {
    EditText title, content, username, imageUrl;
    Button postBtn;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_blog);

        title = findViewById(R.id.blogTitle);
        content = findViewById(R.id.blogContent);
        username = findViewById(R.id.blogUsername);
        imageUrl = findViewById(R.id.blogImageUrl);
        postBtn = findViewById(R.id.blogPostBtn);
        db = FirebaseFirestore.getInstance();

        postBtn.setOnClickListener(v -> {
            String blogTitle = title.getText().toString();
            String blogContent = content.getText().toString();
            String blogUser = username.getText().toString();
            String blogImage = imageUrl.getText().toString();
            String blogDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            if (!blogTitle.isEmpty() && !blogContent.isEmpty() && !blogUser.isEmpty()) {
                HashMap<String, Object> blog = new HashMap<>();
                blog.put("title", blogTitle);
                blog.put("content", blogContent);
                blog.put("username", blogUser);
                blog.put("imageUrl", blogImage);
                blog.put("date", blogDate);

                db.collection("blogs").add(blog).addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Blog Posted", Toast.LENGTH_SHORT).show();
                    finish();
                });
            } else {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
