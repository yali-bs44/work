package com.example.work;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        LinearLayout previewScreenRoot = findViewById(R.id.previewScreenRoot);
        LinearLayout cardContainer = findViewById(R.id.cardContainer);
        ImageView ivPreviewAvatar = findViewById(R.id.ivPreviewAvatar);
        TextView tvPreviewName = findViewById(R.id.tvPreviewName);
        TextView tvPreviewRole = findViewById(R.id.tvPreviewRole);
        TextView tvStatusBadge = findViewById(R.id.tvStatusBadge);
        Button btnEditCard = findViewById(R.id.btnEditCard);

        int avatarRes = getIntent().getIntExtra("EXTRA_AVATAR_RES", R.drawable.avatar_1);
        String fullName = getIntent().getStringExtra("EXTRA_FULL_NAME");
        String roleBio = getIntent().getStringExtra("EXTRA_ROLE_BIO");
        String style = getIntent().getStringExtra("EXTRA_STYLE");
        boolean isDarkMode = getIntent().getBooleanExtra("EXTRA_DARK_MODE", false);

        ivPreviewAvatar.setImageResource(avatarRes);
        tvPreviewName.setText(fullName != null ? fullName.toUpperCase() : "JOHN DOE");
        tvPreviewRole.setText(roleBio != null ? roleBio.toUpperCase() : "UX/UI DESIGNER");

        if (isDarkMode) {
            previewScreenRoot.setBackgroundColor(Color.parseColor("#12181B"));
            cardContainer.setBackgroundColor(Color.parseColor("#1E272B"));
            tvPreviewName.setTextColor(Color.parseColor("#FFFFFF"));
            tvPreviewRole.setTextColor(Color.parseColor("#B0BEC5"));
        } else {
            previewScreenRoot.setBackgroundColor(Color.parseColor("#ECEFF1"));
            cardContainer.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvPreviewName.setTextColor(Color.parseColor("#111111"));
            tvPreviewRole.setTextColor(Color.parseColor("#546E7A"));
        }

        if ("Classic".equalsIgnoreCase(style)) {
            tvStatusBadge.setText("CLASSIC");
            tvStatusBadge.setBackgroundColor(Color.parseColor("#455A64"));
        } else if ("Colorful".equalsIgnoreCase(style)) {
            tvStatusBadge.setText("COLORFUL");
            tvStatusBadge.setBackgroundColor(Color.parseColor("#D81B60"));
        } else {
            tvStatusBadge.setText("MODERN");
            tvStatusBadge.setBackgroundColor(Color.parseColor("#2E7D32"));
        }

        btnEditCard.setOnClickListener(v -> finish());
    }
}
