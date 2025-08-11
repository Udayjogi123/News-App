package com.ws.example.blognewsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnAddBlog, btnViewBlogs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnAddBlog = findViewById(R.id.btnAddBlog);
        btnViewBlogs = findViewById(R.id.btnViewBlogs);

        btnAddBlog.setOnClickListener(v -> startActivity(new Intent(this, AddBlogActivity.class)));
        btnViewBlogs.setOnClickListener(v -> startActivity(new Intent(this, ViewBlogsActivity.class)));
    }
}