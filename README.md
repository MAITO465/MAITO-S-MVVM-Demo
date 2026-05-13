# MAITO'S MVVM Demo - Note Management System 📝

**MAITO MVVM** est une application Android robuste développée dans le cadre du **LAB 19** à l'**ENSA Marrakech**. Elle démontre l'implémentation d'une architecture moderne utilisant les composants de la plateforme Android pour garantir la persistance des données et la fluidité de l'interface utilisateur.

### Auteur : AIT OURAJLI MOHAMED

---

## 🚀 Fonctionnalités
* **Persistance Locale** : Stockage sécurisé des notes via une base de données **Room/SQLite**.
* **Architecture MVVM** : Séparation stricte entre la logique métier, les données et l'interface graphique.
* **Observation en Temps Réel** : Mise à jour automatique de la liste grâce à **LiveData**.
* **Gestion de Configuration** : Les données survivent à la rotation de l'écran grâce au **ViewModel**.
* **UI Moderne** : Interface épurée utilisant des `CardView` et un `RecyclerView` performant.
* **Interactions Intuitives** : 
    * Ajout rapide via le formulaire.
    * Suppression individuelle par **clic long**.
    * Nettoyage complet de la base avec le bouton "Vider tout".

---

## 🏗️ Architecture du Projet
L'application suit scrupuleusement le patron d'architecture **MVVM (Model-View-ViewModel)** recommandé par Google :

1.  **View (MainActivity)** : Gère l'affichage et les interactions utilisateur.
2.  **ViewModel (MaitoViewModel)** : Fournit les données à la vue et survit aux changements d'état.
3.  **Repository (MaitoRepository)** : Point d'accès unique aux données (abstraction de la source).
4.  **Model (MaitoNote & Room DB)** : Représente la structure des données et gère l'accès SQLite via le **DAO**.

---

## 🛠️ Stack Technique
* **Langage** : Java
* **Database** : [Room Persistence Library](https://developer.android.com/training/data-storage/room)
* **Architecture** : ViewModel, LiveData, Repository
* **UI Components** : RecyclerView, CardView, Google Material Design
* **Multithreading** : ExecutorService (pour éviter de bloquer le thread UI)

---

## 📸 Aperçu de l'Application

| Mode Portrait | Mode Paysage |
|---|---|
| <img width="407" height="853" alt="Screenshot 2026-05-13 192920" src="https://github.com/user-attachments/assets/d3f549dd-2b71-4739-baec-c41d3f7b7028" /> | <img width="1876" height="843" alt="Screenshot 2026-05-13 192849" src="https://github.com/user-attachments/assets/92a76a6c-f8a3-4641-95fb-9826255a1059" /> |



https://github.com/user-attachments/assets/aef17b51-2180-4bf2-8adf-264d71dab9d3


---

## 📂 Structure des Packages
```text
com.example.maitomvvm
│
├── data
│   ├── local
│   │   ├── MaitoNote.java      (Entity)
│   │   ├── MaitoDao.java       (DAO Interface)
│   │   └── MaitoDatabase.java  (Room Database)
│   └── MaitoRepository.java    (Data Source abstraction)
│
├── viewmodel
│   └── MaitoViewModel.java     (Logic & Data observation)
│
└── ui
    ├── MainActivity.java       (View)
    └── MaitoAdapter.java       (RecyclerView Logic)
```

---

## ⚙️ Installation
1. Clonez ce dépôt.
2. Ouvrez le projet dans Android Studio.
3. Assurez-vous que le SDK minimal est réglé sur 24.
4. Synchronisez Gradle et lancez l'application sur un émulateur ou un appareil physique.

   
