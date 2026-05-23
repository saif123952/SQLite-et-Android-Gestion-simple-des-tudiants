# Rapport de Laboratoire : Système de Gestion des Apprentis (SQLite)

Ce projet Android implémente une application mobile pour la gestion des données des apprentis en utilisant une base de données locale SQLite. L'application permet d'effectuer les opérations CRUD (Création, Lecture, Recherche, Suppression).

## 🚀 Fonctionnalités
- **Enregistrement** : Ajout d'un nouvel apprenti avec son nom et son prénom.
- **Recherche (Localisation)** : Recherche d'un apprenti par son identifiant unique.
- **Suppression (Retrait)** : Suppression sécurisée d'une entrée de la base de données après vérification.
- **Journalisation** : Suivi des modifications en temps réel via Logcat (`APP_LOG`).

## 🛠️ Architecture Technique
Le projet suit une structure modulaire pour assurer la séparation des préoccupations :
- **Modèle (`models`)** : Classe `Apprenti` représentant l'entité métier.
- **Base de Données (`database`)** : `BaseDeDonneesHelper` gérant la création et la mise à jour des tables SQLite.
- **Service/Opérations (`operations`)** : `ApprentiDataManager` contenant la logique CRUD et l'interaction avec la base.
- **UI (`MainActivity`)** : Gestionnaire d'événements et interface utilisateur moderne.

## 🎨 Interface Utilisateur
L'interface a été conçue avec une palette de couleurs personnalisée :
- **Primaire** : Vert Forêt (`#2E7D32`) pour les actions de validation.
- **Secondaire** : Safran (`#F9A825`) pour la recherche.
- **Alerte** : Rouge pour les suppressions.

![Démonstration de l'application](screenshot.png)
*(Note : Remplacer 'screenshot.png' par une capture d'écran réelle de l'émulateur)*

## 📦 Installation
1. Cloner le repository.
2. Ouvrir avec Android Studio.
3. Compiler et lancer sur un émulateur (API 24+).

---
**Développé dans le cadre du module Développement Mobile.**
