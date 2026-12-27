package com.example.work;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final int[] avatarDrawables = {
            R.drawable.avatar_3,
            R.drawable.avatar_2,
            R.drawable.avatar_3
    };
    private int currentAvatarIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imgProfile = findViewById(R.id.imgProfile);
        ImageButton btnLeft = findViewById(R.id.btnLeft);
        ImageButton btnRight = findViewById(R.id.btnRight);
        EditText etFullName = findViewById(R.id.etFullName);
        EditText etRoleBio = findViewById(R.id.etRoleBio);
        RadioGroup rgStyle = findViewById(R.id.rgStyle);
        Switch switchDarkMode = findViewById(R.id.switchDarkMode);
        Button btnCreateCard = findViewById(R.id.btnCreateCard);

        imgProfile.setImageResource(avatarDrawables[currentAvatarIndex]);

        btnLeft.setOnClickListener(v -> {
            currentAvatarIndex = (currentAvatarIndex - 1 + avatarDrawables.length) % avatarDrawables.length;
            imgProfile.setImageResource(avatarDrawables[currentAvatarIndex]);
        });

        btnRight.setOnClickListener(v -> {
            currentAvatarIndex = (currentAvatarIndex + 1) % avatarDrawables.length;
            imgProfile.setImageResource(avatarDrawables[currentAvatarIndex]);
        });

        btnCreateCard.setOnClickListener(v -> {
            String fullName = etFullName.getText().toString().trim();
            if (fullName.isEmpty()) {
                fullName = "JOHN DOE";
            }

            String roleBio = etRoleBio.getText().toString().trim();
            if (roleBio.isEmpty()) {
                roleBio = "UX/UI DESIGNER";
            }

            int selectedRadioId = rgStyle.getCheckedRadioButtonId();
            String selectedStyle = "Modern";
            if (selectedRadioId != -1) {
                RadioButton selectedRb = findViewById(selectedRadioId);
                selectedStyle = selectedRb.getText().toString();
            }

            boolean isDarkMode = switchDarkMode.isChecked();

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("EXTRA_AVATAR_RES", avatarDrawables[currentAvatarIndex]);
            intent.putExtra("EXTRA_FULL_NAME", fullName);
            intent.putExtra("EXTRA_ROLE_BIO", roleBio);
            intent.putExtra("EXTRA_STYLE", selectedStyle);
            intent.putExtra("EXTRA_DARK_MODE", isDarkMode);
            startActivity(intent);
        });
    }
}
