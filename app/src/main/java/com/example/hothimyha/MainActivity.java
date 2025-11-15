package com.example.hothimyha;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private final HomeFragment homeFragment = new HomeFragment();
    private final CareFragment careFragment = new CareFragment();
    private final StoreFragment storeFragment = new StoreFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        replaceFragment(homeFragment);


        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                replaceFragment(homeFragment);
                return true;
            } else if (itemId == R.id.nav_care) {
                replaceFragment(careFragment);
                return true;
            } else if (itemId == R.id.nav_store) {
                replaceFragment(storeFragment);
                return true;
            }
            return false;
        });
    }

    private void replaceFragment(Fragment fragment) {

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

        for (Fragment existingFragment : getSupportFragmentManager().getFragments()) {
            transaction.hide(existingFragment);
        }

        if (!fragment.isAdded()) {
            transaction.add(R.id.fragment_container, fragment, fragment.getClass().getSimpleName());
        }

        transaction.show(fragment);
        transaction.commit();
    }
}