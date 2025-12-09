package com.mouadh.smarthabittracker.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mouadh.smarthabittracker.R;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Navigation setup is usually done in layout or here if using BottomNav
        // Assuming we might want a bottom nav or just simple fragment replacements.
        // For simplicity and standard practices, let's assume standard NavController
        // usage.
    }
}
