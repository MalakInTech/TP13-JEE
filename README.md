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

![Google Cloud projet](./screenshots/google-cloud-projet.png)

> *[INSÉREZ CAPTURE – Page "Identifiants" avec le client OAuth2 créé]*

### URI de redirection autorisée

```
http://localhost:8080/login/oauth2/code/google
```


---


## 📸 Captures d'écran

### Page d'accueil


### Redirection vers Google (login)


### Page profil après connexion

 
---