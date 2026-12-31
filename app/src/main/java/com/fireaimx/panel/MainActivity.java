package com.fireaimx.panel;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.ui.*;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        if (savedInstanceState == null) {
            show(new HomeFragment());
        }
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment target;
            if (id == R.id.nav_home)        target = new HomeFragment();
            else if (id == R.id.nav_sens)   target = new SensitivityFragment();
            else if (id == R.id.nav_aim)    target = new AimTrainerFragment();
            else if (id == R.id.nav_profile) target = new ProfileFragment();
            else if (id == R.id.nav_settings) target = new SettingsFragment();
            else return false;
            return show(target);
        });
    }

    private boolean show(Fragment f) {
        getSupportFragmentManager().beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(R.id.fragment_container, f)
            .commit();
        return true;
    }
}
