# Sport Tracker API

API REST développée avec **Spring Boot** dans le cadre du module **R3.03 – Agilité / API sous framework Spring** (BUT Informatique, ULCO).

Elle permet de gérer des **utilisateurs** et leurs **séances de sport** (type, date, durée).
![Documentation Swagger de l'API](docs/swagger.png)
## Équipe

| Membre | GitHub | Issues réalisées |
|---|---|---|
| Louis Bacler | [@BacqLouis](https://github.com/BacqLouis) | #1 Entité User, #2 UserService, #3 UserController |
| Kilian Thomas | [@kylianet](https://github.com/kylianet) | #4 Entité Workout, #5 WorkoutService, #6 WorkoutController |
| Isaac Pille-Yard | [@Isaacpille](https://github.com/Isaacpille) | #7 Gestion des erreurs, #8 Collection Bruno, #9 README |

L'organisation du travail suit une démarche agile : backlog d'issues sur GitHub, une branche `feature/<n°>-<nom>` par issue, et une Pull Request relue par un autre membre avant chaque merge dans `main`.

## Stack technique

- Java 21, Spring Boot 4 (Spring Web MVC, Spring Data JPA, Validation)
- PostgreSQL 16
- Hibernate (ORM)
- Lombok
- Docker / Docker Compose
- Bruno (tests des endpoints)

## Architecture

Le projet suit une **architecture en couches** :

```
src/main/java/com/basespringboot/
├── controller/   → Couche présentation : reçoit les requêtes HTTP
├── service/      → Couche métier : règles de gestion
├── repository/   → Couche données : accès à la base (Spring Data JPA)
├── entity/       → Entités JPA (tables de la base)
├── dto/          → Objets échangés avec le client (Request / Response)
└── exception/    → Gestion globale des erreurs
```

**Modèle de données :** un `User` possède plusieurs `Workout` (relation `@ManyToOne` côté Workout, clé étrangère `user_id`).

## Lancer le projet

Prérequis : Docker Desktop.

```bash
docker compose up --build
```

| Service | URL |
|---|---|
| API | http://localhost:8080 |
| Adminer (interface BDD) | http://localhost:8081 |
| PostgreSQL | localhost:5433 |

Pour arrêter : `docker compose down`. Pour repartir d'une base vide : `docker compose down -v`.

## Documentation de l'API

### Users — `/api/users`

| Méthode | Endpoint | Description | Succès |
|---|---|---|---|
| POST | `/api/users` | Créer un utilisateur | 201 |
| GET | `/api/users` | Lister tous les utilisateurs | 200 |
| GET | `/api/users/{id}` | Récupérer un utilisateur | 200 |
| PUT | `/api/users/{id}` | Modifier un utilisateur | 200 |
| DELETE | `/api/users/{id}` | Supprimer un utilisateur | 204 |

Exemple de body :
```json
{
  "firstName": "Isaac",
  "lastName": "Pille-Yard",
  "email": "isaac@test.fr"
}
```
Règles : `firstName` et `lastName` obligatoires, `email` obligatoire, valide et unique.

### Workouts — `/api/workouts`

| Méthode | Endpoint | Description | Succès |
|---|---|---|---|
| POST | `/api/workouts` | Créer une séance | 201 |
| GET | `/api/workouts` | Lister toutes les séances | 200 |
| GET | `/api/workouts?userId={id}` | Lister les séances d'un utilisateur | 200 |
| GET | `/api/workouts/{id}` | Récupérer une séance | 200 |
| PUT | `/api/workouts/{id}` | Modifier une séance | 200 |
| DELETE | `/api/workouts/{id}` | Supprimer une séance | 204 |

Exemple de body :
```json
{
  "type": "Course",
  "date": "2026-12-03",
  "durationMinutes": 45,
  "userId": 1
}
```
Règles : `type` obligatoire, `date` au format `AAAA-MM-JJ`, `durationMinutes` strictement positif, `userId` doit exister.

### Gestion des erreurs

Toutes les erreurs renvoient le même format JSON :
```json
{
  "timestamp": "2026-12-03T12:20:38.548",
  "status": 404,
  "error": "Not Found",
  "message": "User 999 not found",
  "fieldErrors": null
}
```

| Code | Cas |
|---|---|
| 400 | Données invalides (détail champ par champ dans `fieldErrors`) ou JSON mal formé |
| 404 | Utilisateur ou séance introuvable |
| 409 | Email déjà utilisé, ou suppression d'un utilisateur qui a encore des séances |

## Tester avec Bruno

1. Installer [Bruno](https://www.usebruno.com/).
2. **Open Collection** → sélectionner le dossier `bruno/` du projet.
3. En haut à droite, choisir l'environnement **local**.

La collection contient 3 dossiers : **Users** et **Workouts** (CRUD complet), et **Errors** (un exemple de chaque erreur : 404, 400, 409).