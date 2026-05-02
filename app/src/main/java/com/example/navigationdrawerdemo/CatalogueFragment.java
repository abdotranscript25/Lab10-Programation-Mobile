package com.example.navigationdrawerdemo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.fragment.app.ListFragment;
import android.view.View;
import android.widget.ListView;

public class CatalogueFragment extends ListFragment {

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        // Liste de produits personnalisée (au lieu de Item 1, Item 2...)
        String[] produits = {
                "📱 Smartphone X10",
                "💻 Ultrabook Pro",
                "🎧 Écouteurs Sans Fil",
                "⌚ Montre Connectée",
                "📷 Appareil Photo 4K",
                "🔊 Enceinte Bluetooth",
                "🎮 Manette Gaming",
                "💾 SSD 1 To Externe",
                "🖱️ Souris Ergonomique",
                "⌨️ Clavier Mécanique"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getActivity(),
                android.R.layout.simple_list_item_1,  // Layout standard Android
                produits
        );
        setListAdapter(adapter);
    }

    // Optionnel : Ajouter un Toast au clic sur un item de la liste
    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        String selectedItem = (String) getListAdapter().getItem(position);
        Toast.makeText(getActivity(), "Produit sélectionné : " + selectedItem, Toast.LENGTH_SHORT).show();
    }
}