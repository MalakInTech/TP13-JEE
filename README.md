# 🔐 TP Spring Boot – OAuth2 / OpenID Connect avec Google & Keycloak

Ce TP a pour objectif d'implémenter une authentification **OAuth2 / OpenID Connect** dans une application Spring Boot.  
L'utilisateur se connecte via **son compte Google** (ou Keycloak en variante) sans que l'application ne gère elle-même les mots de passe.

### Ce que j'ai appris

- Configurer un client OAuth2 dans Spring Security
- Comprendre le flux Authorization Code (OAuth2)
- Récupérer les informations d'identité via l'ID Token (JWT)
- Protéger des routes avec `SecurityFilterChain`
- (Optionnel) Substituer Google par Keycloak, un IdP local open source

---

## 🛠️ Technologies utilisées

- Java 17 / Spring Boot 3.x
- Spring Security + OAuth2 Client
- Thymeleaf
- Lombok

---

## 🗂️ Architecture du projet


---

## ☁️ Configuration Google Cloud Console

### Création du projet et des identifiants OAuth2

<img width="992" height="645" alt="cloud-projet" src="https://github.com/user-attachments/assets/a38728d8-83e5-4b6b-947b-fd916e2629ec" />

<img width="1920" height="718" alt="cloud-identifiants" src="https://github.com/user-attachments/assets/a32185c4-7c5b-4fd3-a6fe-04b9418a7115" />

---

### URI de redirection autorisée

```
http://localhost:8080/login/oauth2/code/google
```

---


## 📸 Captures d'écran

### Page d'accueil

<img width="1917" height="882" alt="app-login" src="https://github.com/user-attachments/assets/08671c50-aaf8-4c9c-9366-63675ba89c1f" />

---

### Redirection vers Google (login)

<img width="1920" height="882" alt="app-login2" src="https://github.com/user-attachments/assets/cb67ecae-56ea-4974-9e99-5129c5909848" />

---

### Page profil après connexion


 <img width="1920" height="587" alt="app-profil" src="https://github.com/user-attachments/assets/6dc4de9d-956a-4d9c-8916-072518e9db18" />

---
