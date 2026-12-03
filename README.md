# DarBooking - Réservation de maisons à la nuitée

Application Android (Kotlin) permettant à un voyageur de parcourir des maisons de vacances en Tunisie, de consulter une fiche détaillée, de choisir ses dates et de réserver. L'application fonctionne **sans serveur** : les maisons viennent d'un fichier JSON, les réservations sont stockées dans SQLite et le paiement est simulé.

**Auteur** : Firas Abdellatif - GTIC L3C

**Dépôt** : https://github.com/firasabdellatif-netizen/DarBooking

## Fonctionnalités

- Connexion avec l'option « Se souvenir de moi »
- Catalogue de 6 maisons (photo, titre, ville, prix par nuit, note)
- Fiche détaillée (capacité, chambres, description, prix)
- Réservation : dates d'arrivée et de départ, nombre de voyageurs, total calculé (nuits × prix)
- « Mes réservations » : liste lue en base, annulation avec confirmation, message si la liste est vide
- Profil : initiale, nom, nombre de réservations, déconnexion

## Captures d'écran

| Connexion |  Catalogue |
|---|---|---|
| ![Login](captures/01_login.png) |  ![Liste](captures/03_liste_maisons.png) |

| Détail | Réservation | Mes réservations |
|---|---|---|
| ![Détail](captures/04_detail.png) | ![Réservation](captures/05_reservation.png) | ![Réservations](captures/06_mes_reservations.png) |

| Annulation | Liste vide | Profil |
|---|---|---|
| ![Annulation](captures/07_annulation.png) | ![Vide](captures/08_liste_vide.png) | ![Profil](captures/09_profil.png) |

### Traces techniques

**Logs LIFECYCLE (Logcat)**

![Logcat](captures/10_logcat_lifecycle.png)

**Table `reservations` (Database Inspector)**

![Base de données](captures/11_database_inspector.png)

**Environnement de développement (Android Studio + émulateur)**

![Android Studio](captures/12_emulateur_github.png)

## Technologies

- Kotlin, Android SDK (minSdk 24, test sur Pixel 5 API 34)
- Interface : XML (LinearLayout, ScrollView, FrameLayout), ListView avec adaptateurs personnalisés
- Persistance : SharedPreferences (login), fichier JSON dans `assets` (maisons), SQLite (réservations)
- Navigation : Intents explicites avec `putExtra` (objet `Maison` sérialisable)
- Dates : `DatePickerDialog` et `Calendar` (sans `java.time`, pour rester compatible API 24)
- Versioning : Git et GitHub

## Architecture

```
com.example.darbooking
├── BaseActivity.kt            (logs LIFECYCLE communs)
├── LoginActivity.kt           (connexion, SharedPreferences)
├── MainActivity.kt            (liste des maisons, lecture du JSON)
├── DetailActivity.kt          (fiche d'une maison)
├── ReservationActivity.kt     (dates, total, insertion SQLite)
├── MesReservationsActivity.kt (lecture SQLite, annulation)
├── ProfileActivity.kt         (profil, déconnexion)
├── Maison.kt                  (data class, Serializable)
├── MaisonAdapter.kt
├── Reservation.kt             (data class)
├── ReservationAdapter.kt
└── DBHelper.kt                (SQLiteOpenHelper)
```

Layouts : `activity_login`, `activity_main`, `item_maison`, `activity_detail`, `activity_reservation`, `activity_mes_reservations`, `item_reservation`, `activity_profile`.
Données : `assets/maisons.json`.

## Données

**SharedPreferences** (`DarBookingPrefs`) : `USER` et `REMEMBER` (case « Se souvenir de moi »), `CURRENT_USER` (utilisateur connecté, utilisé pour filtrer les réservations).

**Table SQLite `reservations`** :

```sql
CREATE TABLE reservations(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    maison_id INTEGER, titre TEXT, ville TEXT,
    date_arrivee TEXT, date_depart TEXT,
    voyageurs INTEGER, nuits INTEGER, total INTEGER,
    client TEXT
)
```

## Installation

1. Cloner le dépôt : `git clone https://github.com/firasabdellatif-netizen/DarBooking.git`
2. Ouvrir le dossier dans Android Studio et attendre la fin du Gradle sync
3. Lancer sur un émulateur (API 24 ou plus) ou un téléphone, avec **Run**

N'importe quel nom d'utilisateur permet de se connecter : il n'y a pas de serveur d'authentification.

## Correspondance avec les compétences

| Compétence | Où la voir |
|---|---|
| AC1 UI/UX | Layouts XML dans `res/layout`, `item_maison.xml`, captures des écrans, thème orange (`themes.xml`) |
| AC2 Logique Kotlin | Activities, Intents avec `putExtra`, adaptateurs, validation des dates, logs LIFECYCLE (`BaseActivity`) |
| AC3 Persistance | SharedPreferences (`LoginActivity`), `maisons.json`, SQLite (`DBHelper`), capture du Database Inspector |
| AC4 Outillage | Android Studio + émulateur, historique des commits sur GitHub, ce README |

## Historique du projet

Le travail a été versionné avec Git par étapes : catalogue JSON et détail, réservation, mes réservations, finitions, puis livraison (voir l'onglet *Commits* du dépôt).

## Limites connues et améliorations possibles

- Le paiement est simulé et il n'y a pas de serveur : les réservations restent sur l'appareil.
- Il n'y a pas de contrôle de disponibilité : deux voyageurs peuvent réserver les mêmes dates.
- Les dates choisies sont perdues si l'écran de réservation est pivoté.
- Les textes sont écrits en dur dans les layouts, et ils pourraient être déplacés dans `strings.xml` pour la traduction.
- Pistes : favoris, recherche par ville, migration vers RecyclerView et Room.