package com.example.solrecipesfinal1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * אקטיביטי ראשי (מסך התחברות) - העמוד הראשון שנפתח בעת הכניסה לאפליקציה.
 * אחראי על קבלת שם משתמש וסיסמה, אימות השדות (הצגת "שדה חובה" באדום במידה וחסר),
 * ומעבר למסך ההרשמה (RegisterActivity) או לעמוד הבית (HomeActivity) בהתחברות מוצלחת.
 */
public class MainActivity extends AppCompatActivity {

    // רכיבי ה-UI של מסך ההתחברות (משתנים מקושרים לרכיבים ב-XML)
    private TextInputLayout tilUsername; // מעטפת שדה שם משתמש המאפשרת הצגת הודעת שגיאה באדום
    private TextInputLayout tilPassword; // מעטפת שדה סיסמה המאפשרת הצגת הודעת שגיאה באדום
    private TextInputEditText etUsername; // שדה הטקסט של שם המשתמש
    private TextInputEditText etPassword; // שדה הטקסט של הסיסמה
    private MaterialButton btnLogin;     // כפתור ההתחברות
    private TextView tvGoToRegister;     // הטקסט הלחיץ למעבר למסך הרשמה

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // טעינת קובץ העיצוב XML של מסך ההתחברות
        setContentView(R.layout.activity_main);

        // אתחול הרכיבים - קילוח והצבת הרכיבים לפי ה-ID שהוגדר ב-XML
        initViews();

        // הגדרת מאזין ללחיצה על כפתור ההתחברות
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // בדיקת תקינות השדות בעת לחיצה על התחברות
                performLoginValidation();
            }
        });

        // הגדרת מאזין ללחיצה על הקישור למעבר למסך ההרשמה
        tvGoToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // יצירת Intent למעבר ממסך ההתחברות למסך ההרשמה
                Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    /**
     * פונקציה למציאת כל הרכיבים בקובץ ה-XML וקישורם למשתני ה-Java
     */
    private void initViews() {
        tilUsername = findViewById(R.id.tilUsername);
        tilPassword = findViewById(R.id.tilPassword);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);
    }

    /**
     * פונקציית האימות (Validation) למסך ההתחברות.
     * בודקת אם שם המשתמש או הסיסמה ריקים, ובמידה וכן - מציגה "שדה חובה" באדום מתחת לשדה המתאים.
     * במידה והפרטים תקינים - מעבירה את המשתמש לעמוד הבית (HomeActivity) עם שם המשתמש.
     */
    private void performLoginValidation() {
        // איפוס הודעות שגיאה קודמות במידה והיו
        tilUsername.setError(null);
        tilPassword.setError(null);

        // קריאת הטקסט שהזין המשתמש והסרת רווחים מיותרים מהקצוות
        String username = (etUsername.getText() != null) ? etUsername.getText().toString().trim() : "";
        String password = (etPassword.getText() != null) ? etPassword.getText().toString().trim() : "";

        // משתנה דגל למעקב האם הטופס תקין
        boolean isValid = true;

        // בדיקה 1: האם שם המשתמש ריק
        if (username.isEmpty()) {
            // הצגת הודעת שגיאה "שדה חובה" באדום מתחת לשדה שם המשתמש
            tilUsername.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        // בדיקה 2: האם הסיסמה ריקה
        if (password.isEmpty()) {
            // הצגת הודעת שגיאה "שדה חובה" באדום מתחת לשדה הסיסמה
            tilPassword.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        // במידה וכל השדות תקינים
        if (isValid) {
            // הצגת הודעת הצלחה קצרה
            Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show();

            // יצירת Intent למעבר לעמוד הבית (HomeActivity) והעברת שם המשתמש
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.putExtra("USER_NAME", username);
            startActivity(intent);
            finish(); // סגירת מסך ההתחברות כדי שבלחיצה על 'חזור' לא נחזור למסך ההתחברות
        }
    }
}