package com.example.ngothanhhuu_1150070015_th3lab4luyentap.Lab7;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ngothanhhuu_1150070015_th3lab4luyentap.R;

public class Main3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        setupEmojiContentDescription();
    }

    private void setupEmojiContentDescription() {
        TextView happy = findViewById(R.id.emojiHappy);
        TextView smile = findViewById(R.id.emojiSmile);
        TextView selector = findViewById(R.id.emojiSelector);

        happy.setContentDescription(getString(R.string.colored_selector_label));
        smile.setContentDescription(getString(R.string.gradient_shape_label));
        selector.setContentDescription(getString(R.string.selector_shape_label));
    }
}

