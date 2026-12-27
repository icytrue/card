package com.example.card;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import com.google.android.material.textfield.TextInputLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

ImageButton button,button2;
ImageView imageview;
int current = 2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imageview = findViewById(R.id.imageView);
        button = findViewById(R.id.imageButton2);
        button2 = findViewById(R.id.imageButton3);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (current == 2) {
                    imageview.setImageResource(R.drawable.image1);
                    current = 1;
                } else if (current == 1) {
                    imageview.setImageResource(R.drawable.image3);
                    current = 3;
                } else {
                    imageview.setImageResource(R.drawable.image2);
                    current = 2;
                }

            }


        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (current == 2) {
                    imageview.setImageResource(R.drawable.image1);
                    current = 1;
                } else if (current == 1) {
                    imageview.setImageResource(R.drawable.image3);
                    current = 3;
                } else {
                    imageview.setImageResource(R.drawable.image2);
                    current = 2;
                }

            }
            });
        LinearLayout mainLayout = findViewById(R.id.main);
        SwitchMaterial switchDarkMode = findViewById(R.id.SwitchDarkMode);

        TextInputLayout nameLayout = findViewById(R.id.textInputLayoutName);
        TextInputLayout dateLayout = findViewById(R.id.textInputLayoutDate);
        TextInputEditText editTextName = findViewById(R.id.editTextName);
        TextInputEditText editTextDate = findViewById(R.id.editTextDate);

        RadioButton rb1 = findViewById(R.id.radioButton1);
        RadioButton rb2 = findViewById(R.id.radioButton2);
        RadioButton rb3 = findViewById(R.id.radioButton3);

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            int bgColor = isChecked ? Color.parseColor("#121212") : Color.WHITE;
            int textColor = isChecked ? Color.WHITE : Color.BLACK;
            int hintAndStrokeColor = isChecked ? Color.parseColor("#CCCCCC") : Color.parseColor("#666666");
            ColorStateList colorStateList = ColorStateList.valueOf(hintAndStrokeColor);


            mainLayout.setBackgroundColor(bgColor);


            editTextName.setTextColor(textColor);
            editTextDate.setTextColor(textColor);
            nameLayout.setDefaultHintTextColor(colorStateList);
            dateLayout.setDefaultHintTextColor(colorStateList);
            nameLayout.setBoxStrokeColorStateList(colorStateList);
            dateLayout.setBoxStrokeColorStateList(colorStateList);

            rb1.setTextColor(textColor);
            rb2.setTextColor(textColor);
            rb3.setTextColor(textColor);
            rb1.setButtonTintList(colorStateList);
            rb2.setButtonTintList(colorStateList);
            rb3.setButtonTintList(colorStateList);
            switchDarkMode.setTextColor(textColor);
        });
        Button buttonNext = findViewById(R.id.buttonNext);
        buttonNext.setOnClickListener(v -> {
            String selectedColor = "#222222"; // Default dark background if none selected

            if (rb1.isChecked()) {
                selectedColor = "#000000"; // Black
            } else if (rb2.isChecked()) {
                selectedColor = "#D32F2F"; // Red
            } else if (rb3.isChecked()) {
                selectedColor = "#7B1FA2"; // Purple
            }

            // Determine which drawable resource is currently showing
            int selectedImageRes = R.drawable.image2;
            if (current == 1) {
                selectedImageRes = R.drawable.image1;
            } else if (current == 3) {
                selectedImageRes = R.drawable.image3;
            }

            String enteredName = editTextName.getText().toString().trim();
            String enteredDate = editTextDate.getText().toString().trim();

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("bgColor", selectedColor);
            intent.putExtra("imageRes", selectedImageRes);
            intent.putExtra("userName", enteredName);
            intent.putExtra("userDate", enteredDate);
            startActivity(intent);
        });
        }



    }
