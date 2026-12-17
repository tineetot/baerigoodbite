package com.example.borres_foodapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        // for the navbar to navigate properly and switch between the menu and support tabs
        BottomNavigationView bottomNavbar = findViewById(R.id.bottomNavigationView2);
        bottomNavbar.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if(id == R.id.menu) {
                loadFragments(MenuFragment.class);
                return true;
            } else if (id==R.id.support){
                loadFragments(SupportFragment.class);
                return true;
            }
            return false;
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            return insets;
        });
    }

    // to load the fragments in the middle part of the app.
    private void loadFragments(
            Class<? extends Fragment> fragmentClass) {
        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(
                        R.id.fragmentContainerView,
                        fragmentClass,
                        null
                )
                .commit();
    }
}