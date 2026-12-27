package com.example.card;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        LinearLayout main2Layout = findViewById(R.id.main2);
        ImageView previewImage = findViewById(R.id.previewImage);
        TextView tvPreviewName = findViewById(R.id.tvPreviewName);
        TextView tvPreviewDate = findViewById(R.id.tvPreviewDate);
        ImageButton btnEditBack = findViewById(R.id.btnEditBack);
        TextView tvEdit = findViewById(R.id.tvEdit);


        String bgColor = getIntent().getStringExtra("bgColor");
        if (bgColor != null) {
            main2Layout.setBackgroundColor(Color.parseColor(bgColor));
        }


        int imageRes = getIntent().getIntExtra("imageRes", R.drawable.image2);
        previewImage.setImageResource(imageRes);


        String userName = getIntent().getStringExtra("userName");
        String userDate = getIntent().getStringExtra("userDate");

        if (userName != null && !userName.isEmpty()) {
            tvPreviewName.setText(userName);
        }
        if (userDate != null && !userDate.isEmpty()) {
            tvPreviewDate.setText(userDate);
        }


        btnEditBack.setOnClickListener(v -> finish());
        tvEdit.setOnClickListener(v -> finish());
    }
}