# Atelier 5 — Sockets TCP en Java 🔌

> Ateliers en Programmation Concurrentielle et Réseau — 2025/2026

---

## Description

Ce projet contient trois exercices pratiques sur les **sockets TCP en Java**, couvrant la communication client-serveur simple jusqu'à une application de chat multithreadée.

---


## Exercices

### Exercice 1 — Serveur de bienvenue

Le serveur demande le nom du client et lui répond avec un message de bienvenue.

**Fonctionnalités :**
- Connexion TCP simple sur le port `12346`
- Échange de messages via `BufferedReader` / `PrintWriter`

**Exécution :**
```bash
# Terminal 1 — Serveur
cd src
javac Ex1_Bienvenue/Server.java
java Ex1_Bienvenue.Server

# Terminal 2 — Client
java Ex1_Bienvenue.Client
```


### Exercice 2 — Calculatrice TCP

Le client envoie une opération arithmétique (ex : `5 + 3`), le serveur effectue le calcul et renvoie le résultat.

**Fonctionnalités :**
- Opérateurs supportés : `+`, `-`, `*`, `/`
- Gestion de la division par zéro
- Gestion des opérateurs non supportés
- Accepte les formats `5 + 3`, `5+3`, `5  +  3`

**Exécution :**
```bash
# Terminal 1 — Serveur
cd src
javac Ex2_Calculatrice/Server.java
java Ex2_Calculatrice.Server

# Terminal 2 — Client
java Ex2_Calculatrice.Client
```


---

### Exercice 3 — Chat multithreadé

Application de messagerie instantanée multi-clients. Chaque message envoyé est diffusé à tous les clients connectés en temps réel.

**Architecture :**

```
ChatServer          ClientHandler (Thread)       ChatClient
─────────           ──────────────────────       ──────────
ServerSocket  ──►   run() : lit & diffuse   ◄──  Socket
Liste clients       broadcast() à tous           Thread réception
```

**Fonctionnalités :**
- Serveur multithreadé (un thread par client)
- Diffusion (broadcast) des messages à tous les clients
- Pseudo personnalisé à la connexion
- Commande `/quit` pour se déconnecter proprement
- Gestion des déconnexions inattendues

**Exécution :**
```bash
# Terminal 1 — Serveur
cd src
javac Ex3_Chat_multithreade/ChatServer.java Ex3_Chat_multithreade/ClientHandler.java Ex3_Chat_multithreade/ChatClient.java
java Ex3_Chat_multithreade.ChatServer

# Terminal 2 — Client 1
java Ex3_Chat_multithreade.ChatClient

# Terminal 3 — Client 2
java Ex3_Chat_multithreade.ChatClient
```


---

## Prérequis

- Java JDK 8 ou supérieur
- IntelliJ IDEA (recommandé) ou tout autre IDE Java

---


## Concepts clés

| Concept | Classe Java | Rôle |
|---|---|---|
| Serveur TCP | `ServerSocket` | Écoute les connexions entrantes |
| Connexion client | `Socket` | Canal de communication |
| Lecture réseau | `BufferedReader` | Lire les messages reçus |
| Écriture réseau | `PrintWriter` | Envoyer des messages |
| Multithreading | `Thread` / `Runnable` | Gérer plusieurs clients en parallèle |
| Liste partagée | `Collections.synchronizedList` | Accès thread-safe aux clients connectés |

