# 🏦 TP1 – Application Bancaire Ynov (Spring Boot)

Application pédagogique permettant de gérer des clients, des comptes bancaires, l’authentification JWT, ainsi qu’un catalogue d’actions boursières.  
API REST documentée via Swagger + interface web Thymeleaf.

---

## 📌 Fonctionnalités

### 🔐 Authentification & Sécurité
- Inscription / Connexion (`/api/auth/**`)
- JWT + filtre d'authentification
- BCrypt pour les mots de passe
- Sécurisation de toutes les routes `/api/**`

### 👥 Gestion des Clients
- CR
- Validation et exceptions personnalisées

### 💰 Comptes Bancaires
- Solde toujours ≥ 0 (contrainte Liquibase)
- Identifiants ULID
- Consultation et gestion

### 📈 Cours de Bourse
- Table dédiée `stocks`
- Endpoint REST : `GET /api/stocks`
- Récupération sur la page `/stocks`
- Affichage dynamique via Alpine.js
- Accessible seulement si authentifié

### 🌐 Interface Web
- Thymeleaf + Bootstrap
- Pages : login, register, home, stocks
- Navbar avec avatar + dropdown utilisateur

### 📘 Documentation API (Swagger)
➡️ http://localhost:8080/swagger-ui/index.html

---

## 🧱 Architecture

Architecture hexagonale simplifiée :

- **domain/**
    - model : entités (Customer, Account, Stock…)
    - enums : types (TypeAccount…)
    - port : interfaces des repositories
    - usercase : logique métier (ex: ListStocks)

- **infrastructure/**
    - application/config : configuration, injection des cas d’usage, Swagger
    - driven :
        - jdbc : impl repositories JDBC
        - jpa : entités + repositories JPA
    - driving :
        - rest : controllers REST + DTO
        - web : controllers Thymeleaf (HTML)

- **security/** : JWT, filtres, SecurityConfig

---

## 🗄️ Base de Données (Liquibase)

Tables créées :
- clients
- users
- accounts
- stocks

Exemple d’insertion de données (stocks) :

- AAPL – Apple Inc
- MSFT – Microsoft Corp
- NVDA – NVIDIA Corp
- GOOGL – Alphabet
- AMZN – Amazon

---

## ▶️ Lancer le projet

### Avec Maven
mvn spring-boot:run

### Avec Docker (si docker-compose fourni)
docker-compose up --build

---

## 🔑 Exemple d’utilisateur de test

Vous pouvez créer un utilisateur via :
POST /api/auth/register

---

## 🧪 Tests
mvn test

---

## 📜 Licence
Projet pédagogique Ynov – usage éducatif uniquement.
