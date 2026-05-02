package com.example.navigationdrawerdemo;

import android.os.Bundle;
import android.view.Gravity;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Récupérer les vues
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        // Créer une Toolbar (ActionBar personnalisée)
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Configurer le bouton hamburger ☰
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Écouter les clics du menu
        navigationView.setNavigationItemSelectedListener(this);

        // Afficher le fragment Accueil par défaut
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu, new AccueilFragment())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_accueil);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_accueil) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu, new AccueilFragment())
                    .commit();
        } else if (id == R.id.nav_profil) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu, new ProfilFragment())
                    .commit();
        } else if (id == R.id.nav_catalogue) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu, new CatalogueFragment())
                    .commit();
        }

        // Fermer le drawer après le clic
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}