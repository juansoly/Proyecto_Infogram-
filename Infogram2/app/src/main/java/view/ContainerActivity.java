package view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.infogram.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.HashMap;
import java.util.Map;

import view.fragment.HomeFragment;
import view.fragment.ProfileFragment;
import view.fragment.SearchFragment;

public class ContainerActivity extends AppCompatActivity {

    // Declaramos el mapa de fragmentos
    private final Map<Integer, Fragment> fragmentMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_container);

        // Asociar IDs del menú con fragmentos
        fragmentMap.put(R.id.home, new HomeFragment());
        fragmentMap.put(R.id.search, new SearchFragment());
        fragmentMap.put(R.id.profile, new ProfileFragment());

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_view);
        bottomNavigationView.setSelectedItemId(R.id.profile);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = fragmentMap.get(item.getItemId());
            if (selectedFragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.container_frame, selectedFragment)
                        .commit();
                return true;
            }
            return false;
        });

        // Fragment inicial
        bottomNavigationView.setSelectedItemId(R.id.home);
    }
}
