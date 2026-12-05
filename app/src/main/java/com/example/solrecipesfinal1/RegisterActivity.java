package com.example.solrecipesfinal1;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * אקטיביטי הרשמה (RegisterActivity) - מסך יצירת חשבון חדש באפליקציה.
 * מכיל שדות חובה: שם מלא, שם משתמש, סיסמה, מייל, מספר טלפון ומגדר.
 * מבצע אימות מקיף לשדות ומציג הודעות שגיאה "שדה חובה" באדום במידה והשדות ריקים.
 */
public class RegisterActivity extends AppCompatActivity {

    // רכיבי ה-UI של מסך ההרשמה (מעטפות השדות להצגת שגיאות באדום)
    private TextInputLayout tilFullName;
    private TextInputLayout tilRegUsername;
    private TextInputLayout tilRegPassword;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPhone;

    // שדות הקלט להזנת הטקסט
    private TextInputEditText etFullName;
    private TextInputEditText etRegUsername;
    private TextInputEditText etRegPassword;
    private TextInputEditText etEmail;
    private TextInputEditText etPhone;

    // רכיבי בחירת מגדר (RadioGroup לנקבה / זכר / אחר)
    private RadioGroup rgGender;
    private TextView tvGenderError;

    // כפתור הרשמה וקישור חזרה להתחברות
    private MaterialButton btnRegisterSubmit;
    private TextView tvGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // טעינת קובץ העיצוב XML של מסך ההרשמה
        setContentView(R.layout.activity_register);

        // אתחול וקישור כל רכיבי ה-UI מ-XML ל-Java
        initViews();

        // הגדרת מאזין בלחיצה על כפתור ההרשמה
        btnRegisterSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ביצוע אימות שדות ההרשמה בעת לחיצה
                performRegistrationValidation();
            }
        });

        // הגדרת מאזין בלחיצה על קישור החזרה למסך ההתחברות
        tvGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // סגירת מסך ההרשמה וחזרה למסך ההתחברות הראשי
                finish();
            }
        });
    }

    /**
     * פונקציה למציאת כל הרכיבים בקובץ ה-XML וקישורם למשתני ה-Java
     */
    private void initViews() {
        tilFullName = findViewById(R.id.tilFullName);
        tilRegUsername = findViewById(R.id.tilRegUsername);
        tilRegPassword = findViewById(R.id.tilRegPassword);
        tilEmail = findViewById(R.id.tilEmail);
        tilPhone = findViewById(R.id.tilPhone);

        etFullName = findViewById(R.id.etFullName);
        etRegUsername = findViewById(R.id.etRegUsername);
        etRegPassword = findViewById(R.id.etRegPassword);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);

        rgGender = findViewById(R.id.rgGender);
        tvGenderError = findViewById(R.id.tvGenderError);

        btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);
    }

    /**
     * פונקציית האימות (Validation) למסך ההרשמה.
     * בודקת את ששת השדות (שם מלא, שם משתמש, סיסמה, מייל, טלפון ומגדר).
     * במידה ושדה חסר - מציגה "שדה חובה" באדום.
     */
    private void performRegistrationValidation() {
        // איפוס כל הודעות השגיאה הקודמות
        clearErrors();

        // קריאת הערכים שהוזנו בשדות הטקסט
        String fullName = (etFullName.getText() != null) ? etFullName.getText().toString().trim() : "";
        String username = (etRegUsername.getText() != null) ? etRegUsername.getText().toString().trim() : "";
        String password = (etRegPassword.getText() != null) ? etRegPassword.getText().toString().trim() : "";
        String email = (etEmail.getText() != null) ? etEmail.getText().toString().trim() : "";
        String phone = (etPhone.getText() != null) ? etPhone.getText().toString().trim() : "";

        boolean isValid = true;

        // 1. בדיקת שם מלא
        if (fullName.isEmpty()) {
            tilFullName.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        // 2. בדיקת שם משתמש
        if (username.isEmpty()) {
            tilRegUsername.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        // 3. בדיקת סיסמה
        if (password.isEmpty()) {
            tilRegPassword.setError(getString(R.string.error_required_field));
            isValid = false;
        }

        // 4. בדיקת מייל (בדיקה אם ריק + אימות תקינות כתובת אימייל)
        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.error_required_field));
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(getString(R.string.error_invalid_email));
            isValid = false;
        }

        // 5. בדיקת מספר טלפון (בדיקה אם ריק + אורך מינימלי)
        if (phone.isEmpty()) {
            tilPhone.setError(getString(R.string.error_required_field));
            isValid = false;
        } else if (phone.length() < 9) {
            tilPhone.setError(getString(R.string.error_invalid_phone));
            isValid = false;
        }

        // 6. בדיקת בחירת מגדר ב-RadioGroup
        if (rgGender.getCheckedRadioButtonId() == -1) {
            tvGenderError.setText(R.string.error_gender_required);
            tvGenderError.setVisibility(View.VISIBLE);
            isValid = false;
        }

        // במידה וכל הפרטים תקינים ומלאים
        if (isValid) {
            // הצגת הודעת הצלחה
            Toast.makeText(this, getString(R.string.registration_success), Toast.LENGTH_LONG).show();
            // סגירת מסך ההרשמה וחזרה למסך ההתחברות
            finish();
        }
    }

    /**
     * פונקציית עזר למחיקת כל הודעות השגיאה מהשדות
     */
    private void clearErrors() {
        tilFullName.setError(null);
        tilRegUsername.setError(null);
        tilRegPassword.setError(null);
        tilEmail.setError(null);
        tilPhone.setError(null);
        tvGenderError.setVisibility(View.GONE);
    }
}