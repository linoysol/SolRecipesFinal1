package com.example.solrecipesfinal1;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

/**
 * אקטיביטי עמוד הבית (HomeActivity) - המסך הראשי של האפליקציה שאליו המשתמש מגיע לאחר התחברות.
 * המסך מציג ברכה אישית ("שלום, [שם משתמש]"), שורת חיפוש מתכונים ראשונית,
 * וכרטיסיות רעיונות למתכונים וכלים מהירים כבסיס להמשך פיתוח האפליקציה.
 */
public class HomeActivity extends AppCompatActivity {

    // משתני רכיבי ה-UI בעמוד הבית
    private TextView tvGreeting;           // טקסט ברכה אישית ("שלום, שם משתמש")
    private EditText etSearchRecipe;       // שדה חיפוש מתכונים
    private MaterialCardView cardTimer;    // כרטיסיית כלי טיימר אפייה
    private MaterialCardView cardConversions; // כרטיסיית כלי דפי המרות
    private MaterialCardView cardRecipe1;  // כרטיסיית מתכון לדוגמה 1
    private MaterialCardView cardRecipe2;  // כרטיסיית מתכון לדוגמה 2
    private MaterialCardView cardRecipe3;  // כרטיסיית מתכון לדוגמה 3

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // טעינת קובץ העיצוב XML של עמוד הבית
        setContentView(R.layout.activity_home);

        // מציאת הרכיבים וקישורם מ-XML ל-Java
        initViews();

        // קבלת שם המשתמש שהועבר מ-MainActivity (מסך ההתחברות)
        setupGreeting();

        // הגדרת מאזינים לכרטיסיות (הכנה ללחיצה בעתיד)
        setupClickListeners();
    }

    /**
     * פונקציה למציאת כל הרכיבים בקובץ ה-XML וקישורם למשתני ה-Java
     */
    private void initViews() {
        tvGreeting = findViewById(R.id.tvGreeting);
        etSearchRecipe = findViewById(R.id.etSearchRecipe);
        cardTimer = findViewById(R.id.cardTimer);
        cardConversions = findViewById(R.id.cardConversions);
        cardRecipe1 = findViewById(R.id.cardRecipe1);
        cardRecipe2 = findViewById(R.id.cardRecipe2);
        cardRecipe3 = findViewById(R.id.cardRecipe3);
    }

    /**
     * פונקציה לקבלת שם המשתמש מה-Intent והצגת הברכה "שלום, [שם משתמש]" בכותרת
     */
    private void setupGreeting() {
        // שליפת שם המשתמש שעבר ב-Intent ממסך ההתחברות
        String username = getIntent().getStringExtra("USER_NAME");

        // בדיקה האם הועבר שם משתמש תקין
        if (username != null && !username.trim().isEmpty()) {
            // עיצוב הברכה בצורה: "שלום, [שם משתמש]"
            String greetingText = getString(R.string.greeting_format, username);
            tvGreeting.setText(greetingText);
        } else {
            // ברירת מחדל במידה ולא עבר שם משתמש
            tvGreeting.setText("שלום!");
        }
    }

    /**
     * פונקציית הכנה להוספת בלוקי הלחיצה בעתיד (העברת המשתמש למתכון המלא / טיימר / המרות)
     */
    private void setupClickListeners() {
        // בלחיצה על כרטיסיית מתכון לדוגמה 1 (כאן בהמשך ניכנס לעמוד המתכון המלא)
        cardRecipe1.setOnClickListener(v -> 
            Toast.makeText(HomeActivity.this, "בהמשך: מעבר למתכון עוגת שוקולד", Toast.LENGTH_SHORT).show()
        );

        // בלחיצה על כרטיסיית מתכון לדוגמה 2
        cardRecipe2.setOnClickListener(v -> 
            Toast.makeText(HomeActivity.this, "בהמשך: מעבר למתכון פסטה", Toast.LENGTH_SHORT).show()
        );

        // בלחיצה על כרטיסיית מתכון לדוגמה 3
        cardRecipe3.setOnClickListener(v -> 
            Toast.makeText(HomeActivity.this, "בהמשך: מעבר למתכון מאפינס", Toast.LENGTH_SHORT).show()
        );

        // בלחיצה על טיימר
        cardTimer.setOnClickListener(v -> 
            Toast.makeText(HomeActivity.this, "בהמשך: מעבר לעמוד טיימר", Toast.LENGTH_SHORT).show()
        );

        // בלחיצה על המרות
        cardConversions.setOnClickListener(v -> 
            Toast.makeText(HomeActivity.this, "בהמשך: מעבר לעמוד המרות", Toast.LENGTH_SHORT).show()
        );
    }
}