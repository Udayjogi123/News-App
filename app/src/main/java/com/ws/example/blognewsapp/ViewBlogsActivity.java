package com.ws.example.blognewsapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class ViewBlogsActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    BlogAdapter adapter;
    List<BlogModel> blogList;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_blogs);

        recyclerView = findViewById(R.id.blogsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        blogList = new ArrayList<>();
        adapter = new BlogAdapter(blogList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        db.collection("blogs").get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                QuerySnapshot snapshots = task.getResult();
                for (DocumentSnapshot doc : snapshots.getDocuments()) {
                    BlogModel blog = doc.toObject(BlogModel.class);
                    blogList.add(blog);
                }
                adapter.notifyDataSetChanged();
            }
        });
    }
}
