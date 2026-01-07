ComplaintFlow - Plan de Projet
## Phase 1 : Configuration Initiale & Architecture
- [x] Créer l'architecture du projet (structure des dossiers)
- [ ] Initialiser le projet frontend Next.js
- [x] Initialiser le projet backend Spring Boot
- [x] Configurer MongoDB et les connexions
- [x] Définir les variables d'environnement

## Phase 2 : Modélisation des Données (Backend)
- [x] Créer le modèle Utilisateur (User)
- [x] Créer le modèle Client (Customer)
- [x] Créer le modèle Plainte (Complaint)
- [x] Créer le modèle Catégorie (Category)
- [x] Créer le modèle Commentaire (Comment)
- [x] Configurer les relations entre entités

## Phase 3 : Backend - Authentification & Sécurité
- [x] Implémenter l'authentification JWT
- [x] Créer le système de gestion des rôles (RBAC)
- [x] Développer les endpoints de login/logout
- [x] Implémenter les filtres de sécurité
- [x] Configurer CORS

## Phase 4 : Backend - API Gestion des Utilisateurs
- [x] Créer le repository Utilisateur
- [x] Développer le service métier Utilisateur
- [x] Créer les endpoints CRUD utilisateurs
- [x] Implémenter l'activation/désactivation de comptes
- [x] Ajouter la validation des données

## Phase 5 : Backend - API Gestion des Clients
- [x] Créer le repository Client
- [x] Développer le service métier Client
- [x] Créer les endpoints CRUD clients
- [x] Implémenter la récupération de l'historique des plaintes
- [x] Ajouter la recherche et filtrage de clients

## Phase 6 : Backend - API Gestion des Plaintes
- [x] Créer le repository Plainte
- [x] Développer le service métier Plainte
- [x] Créer les endpoints de création de plainte
- [x] Implémenter l'assignation des plaintes (auto/manuelle)
- [x] Développer la gestion des statuts
- [x] Ajouter la gestion des commentaires et pièces jointes
- [x] Implémenter la recherche et filtrage avancés

## Phase 7 : Backend - Système SLA
- [x] Créer le modèle SLA par catégorie
- [x] Développer le calcul automatique des délais
- [x] Implémenter le système d'alertes SLA
- [x] Créer le mécanisme d'escalade automatique
- [x] Ajouter les endpoints de gestion SLA

## Phase 8 : Backend - Notifications
- [x] Créer le système de notification interne
- [x] Implémenter les notifications d'assignation
- [x] Développer les alertes de dépassement SLA
- [x] Ajouter les notifications de résolution
- [x] Créer les endpoints de récupération des notifications

## Phase 9 : Backend - Statistiques & Dashboard
- [x] Développer les statistiques globales (total plaintes)
- [x] Créer les statistiques par statut
- [x] Calculer le temps moyen de résolution
- [x] Implémenter les statistiques par agent
- [x] Développer les statistiques par catégorie
- [x] Créer les endpoints de dashboard
Phase 10 : Frontend - Configuration & Architecture
 Configurer Next.js avec TypeScript
 Configurer TailwindCSS (ou CSS modules)
 Créer la structure des dossiers (components, pages, services)
 Configurer Axios/Fetch pour les appels API
 Mettre en place le state management (Context API ou Zustand)
Phase 11 : Frontend - Authentification
 Créer la page de login
 Implémenter le formulaire de connexion
 Gérer le stockage du token JWT
 Créer le système de routing protégé
 Développer le composant de déconnexion
Phase 12 : Frontend - Layout & Navigation
 Créer le layout principal avec sidebar
 Développer la barre de navigation
 Implémenter le menu selon les rôles
 Créer le header avec profil utilisateur
 Ajouter les notifications dans le header
Phase 13 : Frontend - Gestion des Utilisateurs
 Créer la page liste des utilisateurs
 Développer le formulaire de création d'utilisateur
 Implémenter le formulaire de modification
 Ajouter la gestion des rôles dans l'interface
 Créer les actions d'activation/désactivation
Phase 14 : Frontend - Gestion des Clients
 Créer la page liste des clients
 Développer le formulaire de création de client
 Implémenter le formulaire de modification
 Ajouter la recherche et filtrage
 Créer la page détail client avec historique
Phase 15 : Frontend - Gestion des Plaintes
 Créer la page liste des plaintes
 Développer le formulaire de création de plainte
 Implémenter la page détail de plainte
 Ajouter le système de commentaires
 Développer la gestion des statuts
 Implémenter l'upload de pièces jointes
 Créer les filtres avancés (statut, catégorie, urgence)
Phase 16 : Frontend - Assignation & Workflow
 Créer l'interface d'assignation de plaintes
 Développer le workflow de traitement
 Implémenter les changements de statut
 Ajouter la visualisation du temps restant (SLA)
 Créer les alertes visuelles de dépassement
Phase 17 : Frontend - Dashboard & Statistiques
 Créer la page tableau de bord
 Développer les cartes de statistiques clés
 Implémenter les graphiques (plaintes par statut)
 Ajouter les graphiques par catégorie
 Créer les graphiques de performance par agent
 Développer le graphique d'évolution temporelle
Phase 18 : Frontend - Notifications
 Créer le panneau de notifications
 Implémenter le badge de compteur
 Développer le système de marquage "lu/non-lu"
 Ajouter les sons/alertes (optionnel)
Phase 19 : Tests & Validation
 Tester tous les endpoints API (Postman)
 Tester le flux d'authentification
 Valider le workflow complet des plaintes
 Tester le système SLA et escalades
 Vérifier les statistiques et dashboard
 Tester la responsiveness du frontend
 Valider les permissions par rôle
Phase 20 : Documentation & Déploiement
 Rédiger le guide d'utilisation
 Documenter les API (Swagger/OpenAPI)
 Créer la collection Postman
 Préparer les scripts de déploiement
 Déployer le backend (Render/Railway)
 Déployer le frontend (Vercel)
 Rédiger le rapport de projet