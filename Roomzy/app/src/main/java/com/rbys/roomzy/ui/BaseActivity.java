package com.rbys.roomzy.ui;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.rbys.roomzy.R;

public abstract class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupSystemBars();
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        setupSystemBars();
        setupWindowInsets();
    }

    @Override
    public void setContentView(View view) {
        super.setContentView(view);
        setupSystemBars();
        setupWindowInsets();
    }

    private void setupSystemBars() {
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.surface));
            window.setNavigationBarColor(ContextCompat.getColor(this, R.color.surface));

            WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, window.getDecorView());
            if (controller != null) {
                controller.setAppearanceLightStatusBars(true);
                controller.setAppearanceLightNavigationBars(true);
            }
        }
    }

    protected void setupWindowInsets() {
        View content = findViewById(android.R.id.content);
        if (content != null) {
            ViewCompat.setOnApplyWindowInsetsListener(content, (v, windowInsets) -> {
                Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());

                View bottomNav = v.findViewById(R.id.bottomNavManager);
                if (bottomNav == null) {
                    bottomNav = v.findViewById(R.id.bottomNavTenant);
                }

                if (bottomNav != null) {
                    // Screen with BottomNavigationView:
                    // Apply insets.top to content so the status bar clock and battery never overlap the top header/greeting.
                    // BottomNav handles its own bottom padding so its white background extends behind system nav and items are padded above it.
                    v.setPadding(insets.left, insets.top, insets.right, 0);
                    bottomNav.setPadding(insets.left, 0, insets.right, insets.bottom);
                } else {
                    // Screen without BottomNav (forms, details, lists):
                    // Apply both top and bottom insets to content so neither status bar nor system navigation covers buttons/content.
                    v.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                }

                return windowInsets;
            });
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (ev.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (v instanceof EditText) {
                int[] location = new int[2];
                v.getLocationOnScreen(location);
                float x = ev.getRawX();
                float y = ev.getRawY();
                if (x < location[0] || x > location[0] + v.getWidth()
                        || y < location[1] || y > location[1] + v.getHeight()) {
                    v.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                    if (imm != null) {
                        imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }
}
