# 🧭 Lab 10 : Navigation Drawer & Fragments

## 📱 Application Android avec Menu Latéral et Fragments Dynamiques

---

## 🎯 Objectif du Laboratoire

Créer une application Android intégrant un **menu de navigation latéral (Navigation Drawer)** permettant de naviguer entre plusieurs **fragments** dans une seule activité. L'application charge dynamiquement le contenu en fonction de la sélection de l'utilisateur.

---

## 🧠 Concepts Clés Appris

### 1. Navigation Drawer (Menu Latéral)
- Menu coulissant depuis le bord gauche de l'écran
- Accessible par swipe ou clic sur l'icône hamburger ☰
- Composé de `DrawerLayout` + `NavigationView`

### 2. Fragments
- Composants d'interface réutilisables avec leur propre cycle de vie
- Permettent une navigation fluide sans changer d'Activity
- Gérés par `FragmentManager` et `FragmentTransaction`

### 3. FragmentManager & Transactions
- `beginTransaction()` : démarre une transaction
- `.replace(R.id.conteneur, new MonFragment())` : remplace le fragment affiché
- `.commit()` : applique les changements

### 4. ListFragment
- Fragment spécialisé pour afficher une liste
- Utilise un `ArrayAdapter` pour lier les données à l'interface

---

## 🛠️ Technologies Utilisées

| Technologie | Version |
|-------------|---------|
| Android Studio | Hedgehog / Giraffe+ |
| Langage | Java |
| SDK Minimum | API 24 (Android 7.0 Nougat) |
| Bibliothèques | Material Design, AndroidX |

---
## 📸 Captures d'écran

### Écran d'accueil - Fragment Accueil (Layout)

<img width="1057" height="763" alt="AccueilLay1" src="https://github.com/user-attachments/assets/07864c8a-8a82-4bc3-b86b-36a3fc6387e8" />

*Affichage du fragment Accueil avec fond vert et icône maison*

### Fragment Profil (Layout)

<img width="1055" height="747" alt="ProfilLay1" src="https://github.com/user-attachments/assets/793f042e-8a07-439c-9185-723dc81dabec" />

*Affichage du fragment Profil avec fond orange et icône utilisateur*

### MainActivity

<img width="1060" height="778" alt="Main1" src="https://github.com/user-attachments/assets/6023aacd-ca57-4ef8-b8fe-d03cebb5efcd" />

<img width="888" height="762" alt="Main2" src="https://github.com/user-attachments/assets/29de5da4-7eb5-4eb6-80d7-f0f9fba0118d" />

<img width="815" height="221" alt="Main3" src="https://github.com/user-attachments/assets/2a188214-b8a4-46a0-baa5-f10584652fdc" />


### Les fragments (classes)

<img width="901" height="533" alt="AccueilFr1" src="https://github.com/user-attachments/assets/ce0c0a7a-6b9b-4bca-963c-30a74d94889b" />

<img width="902" height="759" alt="CatalogueFr1" src="https://github.com/user-attachments/assets/14cb869c-9046-4aa0-9d92-532a09df1807" />

<img width="951" height="388" alt="CatalogueFr2" src="https://github.com/user-attachments/assets/bd89da28-8c9c-4e56-a5b7-988204ede605" />

<img width="926" height="442" alt="ProfileFr1" src="https://github.com/user-attachments/assets/b2d61bcf-adc0-49d1-8b1d-ec1717395c86" />

---

## 🎥 Démonstration vidéo



https://github.com/user-attachments/assets/54838296-9ec4-443e-b690-8377f95c852b


---

## 📋 Fonctionnalités Implémentées

| Fonctionnalité | Statut |
|----------------|--------|
| Menu latéral (Navigation Drawer) | ✅ |
| Bouton hamburger ☰ avec Toolbar | ✅ |
| 3 fragments différents | ✅ |
| Navigation entre fragments | ✅ |
| Fragment par défaut au démarrage | ✅ |
| ListFragment avec ArrayAdapter | ✅ |
| Toast lors du clic sur un item | ✅ |
| Fermeture automatique du menu après clic | ✅ |

---

## 📚 Résumé Pédagogique

### Ce que j'ai appris dans ce laboratoire

Ce laboratoire m'a permis de maîtriser les concepts fondamentaux de la navigation modulaire sous Android.

---

### 🧠 Notions clés intégrées

| Notion | Description |
|--------|-------------|
| **Navigation Drawer** | Menu latéral coulissant accessible par swipe ou clic sur l'icône hamburger ☰ |
| **Fragment** | Composant d'interface réutilisable avec son propre cycle de vie |
| **FragmentManager** | Gestionnaire qui contrôle les transactions entre fragments |
| **FragmentTransaction** | Opération atomique (replace, add, remove, attach, detach) |
| **FrameLayout** | Conteneur vide servant de zone d'affichage dynamique pour les fragments |
| **ListFragment** | Fragment spécialisé affichant automatiquement une ListView |
| **ArrayAdapter** | Pont entre les données (tableau/collection) et l'affichage (liste) |
| **ActionBarDrawerToggle** | Synchronisation du bouton hamburger avec l'ouverture/fermeture du drawer |
| **Toast** | Notification temporaire qui apparaît puis disparaît automatiquement |

---

## 👨‍💻 Auteur

| Élément | Information |
|---------|-------------|
| **Nom** | El Hachilmi Abdelhamid |
| **GitHub** | [abdotranscript25](https://github.com/abdotranscript25) |
| **Lab** | Programmation Mobile - Lab 10 |
| **Cours** | Développement Android |

---

## 📅 Version

| Élément | Information |
|---------|-------------|
| **Date** | Mai 2026 |
