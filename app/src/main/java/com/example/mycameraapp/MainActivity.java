package com.example.mycameraapp; // שנו לשם החבילה שלכם

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // הגדרת המשתנים לרכיבים במסך
    private ImageView ivImage;
    private TextView tvStatus;
    private Button btnCamera, btnGallery, btnClear;

    // ---------------------------------------------------------
    // שלב א: הגדרת ה-Launchers (החוזים)
    // אלו משתנים שמקשיבים לתוצאה שתחזור מהמצלמה או מהגלריה
    // ---------------------------------------------------------

    // 1. משגר למצלמה - מחזיר Bitmap (תמונה קטנה/Thumbnail)
    private final ActivityResultLauncher<Void> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicturePreview(),
            result -> {
                if (result != null) {
                    // הצילום הצליח!
                    ivImage.setImageBitmap(result);
                    tvStatus.setText("סטטוס: צולם בהצלחה! ✅");
                } else {
                    // המשתמש ביטל את הצילום
                    tvStatus.setText("סטטוס: הצילום בוטל ❌");
                }
            }
    );

    // 2. משגר לגלריה - מחזיר Uri (כתובת של הקובץ בזיכרון)
    private final ActivityResultLauncher<String> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            result -> {
                if (result != null) {
                    // בחירת התמונה הצליחה!
                    ivImage.setImageURI(result);
                    tvStatus.setText("סטטוס: נבחרה תמונה מהגלריה ✅");
                } else {
                    // המשתמש יצא מהגלריה ללא בחירה
                    tvStatus.setText("סטטוס: לא נבחרה תמונה ❌");
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // קישור המשתנים לרכיבים ב-XML
        ivImage = findViewById(R.id.ivImage);
        tvStatus = findViewById(R.id.tvStatus);
        btnCamera = findViewById(R.id.btnCamera);
        btnGallery = findViewById(R.id.btnGallery);
        btnClear = findViewById(R.id.btnClear);

        // ---------------------------------------------------------
        // שלב ב: הפעלת הכפתורים
        // ---------------------------------------------------------

        // לחיצה על "צלם תמונה" - מפעילה את הלאנצ'ר של המצלמה
        btnCamera.setOnClickListener(v -> {
            cameraLauncher.launch(null);
        });

        // לחיצה על "בחר מהגלריה" - מפעילה את הלאנצ'ר של הגלריה עם סוג קובץ "תמונה"
        btnGallery.setOnClickListener(v -> {
            galleryLauncher.launch("image/*");
        });

        // לחיצה על "נקה" - מוחקת את התמונה ומאפסת את הטקסט
        btnClear.setOnClickListener(v -> {
            ivImage.setImageDrawable(null); // מחיקת התמונה
            tvStatus.setText("סטטוס: התמונה נמחקה 🗑️");
        });
    }
}