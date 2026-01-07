Plan d'Implémentation - ComplaintFlow CRM
Guide détaillé pour développer un système de gestion des plaintes clients avec Next.js, Spring Boot et MongoDB.

📋 Vue d'ensemble du projet
ComplaintFlow est un CRM centralisé pour gérer les plaintes et réclamations clients. Il permet un suivi structuré, des alertes SLA, des statistiques détaillées et une meilleure expérience client.

Stack Technique
Frontend : Next.js 14+ (React, TypeScript)
Backend : Spring Boot 3.x (Java 17+)
Base de données : MongoDB
Authentification : JWT (JSON Web Tokens)
Déploiement : Vercel (frontend) + Render/Railway (backend)
🎯 Architecture du Projet
Base de données
Backend - Spring Boot
Frontend - Next.js
Pages Next.js
Components React
API Services
State Management
Controllers REST
Services
Repositories
Security JWT
MongoDB
📂 Structure des Dossiers
Backend (Spring Boot)
complaint-flow-backend/
├── src/main/java/com/complaintflow/
│   ├── config/              # Configuration (Security, CORS, MongoDB)
│   ├── controller/          # REST Controllers
│   ├── model/              # Entités MongoDB
│   ├── repository/         # Repositories MongoDB
│   ├── service/            # Logique métier
│   ├── dto/                # Data Transfer Objects
│   ├── security/           # JWT, Filtres de sécurité
│   └── exception/          # Gestion des erreurs
├── src/main/resources/
│   ├── application.properties
│   └── application-dev.properties
└── pom.xml
Frontend (Next.js)
complaint-flow-frontend/
├── app/                    # App Router Next.js 14
│   ├── (auth)/            # Pages authentification
│   ├── (dashboard)/       # Pages protégées
│   │   ├── complaints/    # Gestion plaintes
│   │   ├── clients/       # Gestion clients
│   │   ├── users/         # Gestion utilisateurs
│   │   └── dashboard/     # Tableau de bord
│   └── api/               # API routes (optionnel)
├── components/            # Composants réutilisables
│   ├── ui/               # Composants UI basiques
│   ├── forms/            # Formulaires
│   ├── charts/           # Graphiques
│   └── layout/           # Layout, Header, Sidebar
├── services/             # Services API
├── hooks/                # Custom hooks
├── lib/                  # Utilities
├── types/                # Types TypeScript
└── public/               # Assets statiques
🗄️ Modèle de Données MongoDB
Collection: users
{
  _id: ObjectId,
  nom: String,
  email: String,
  motDePasse: String,  // Hash BCrypt
  role: String,        // ADMIN, AGENT, SUPERVISEUR
  actif: Boolean,
  dateCreation: Date,
  derniereConnexion: Date
}
Collection: clients
{
  _id: ObjectId,
  nom: String,
  contact: String,
  email: String,
  typeClient: String,  // PARTICULIER, ENTREPRISE
  dateCreation: Date
}
Collection: plaintes
{
  _id: ObjectId,
  clientId: ObjectId,
  categorie: String,      // TECHNIQUE, FINANCIERE, SERVICE, AUTRE
  description: String,
  statut: String,         // OUVERTE, EN_COURS, RESOLUE, FERMEE, ESCALADEE
  priorite: String,       // FAIBLE, MOYENNE, HAUTE, CRITIQUE
  canal: String,          // GUICHET, TELEPHONE, EMAIL
  agentId: ObjectId,      // Agent assigné
  dateCreation: Date,
  dateResolution: Date,
  delaiSLA: Number,       // En heures
  tempsRestant: Number,   // Calculé
  commentaires: [
    {
      auteurId: ObjectId,
      texte: String,
      date: Date
    }
  ],
  piecesJointes: [
    {
      nom: String,
      url: String,
      taillle: Number
    }
  ]
}
Collection: categories
{
  _id: ObjectId,
  nom: String,
  description: String,
  delaiSLA: Number,  // En heures
  actif: Boolean
}
Collection: notifications
{
  _id: ObjectId,
  utilisateurId: ObjectId,
  type: String,        // ASSIGNATION, ALERTE_SLA, RESOLUTION
  message: String,
  plainteId: ObjectId,
  lu: Boolean,
  dateCreation: Date
}
🔐 Système d'Authentification & Rôles
Flux JWT
Login : User envoie email/password → Backend valide → Retourne JWT token
Stockage : Frontend stocke le token (localStorage/cookies)
Requêtes : Chaque requête inclut Authorization: Bearer <token>
Validation : Backend décode le JWT et vérifie les permissions
Permissions par Rôle
Fonctionnalité	Admin	Superviseur	Agent
Gestion utilisateurs	✅	❌	❌
Gestion catégories/SLA	✅	✅	❌
Créer plaintes	✅	✅	✅
Assigner plaintes	✅	✅	❌
Traiter ses plaintes	✅	✅	✅
Voir toutes plaintes	✅	✅	❌ (ses plaintes uniquement)
Statistiques globales	✅	✅	❌ (ses stats uniquement)
🔄 Workflow des Plaintes
Création
Assignation
Traitement terminé
Dépassement SLA
Réassignation
Validation client
Réouverture
OUVERTE
EN_COURS
RESOLUE
ESCALADEE
FERMEE
⏱️ Système SLA (Service Level Agreement)
Logique de calcul
À la création d'une plainte, le délai SLA est récupéré depuis la catégorie
dateEcheance = dateCreation + delaiSLA (heures)
tempsRestant est calculé en temps réel
Si tempsRestant < 0 → Alerte + possibilité d'escalade automatique
Escalade automatique
Peut être déclenchée automatiquement via un scheduler (cron job)
Change le statut en ESCALADEE
Réassigne à un superviseur
Envoie une notification
📊 Dashboard & Statistiques
Indicateurs Clés (KPI)
Total des plaintes (tous statuts)
Plaintes ouvertes (non résolues)
Taux de résolution (résolues / total)
Temps moyen de résolution (en heures)
Plaintes en retard SLA (dépassement)
Graphiques
Plaintes par statut (Camembert ou barres)
Plaintes par catégorie (Barres)
Performance par agent (Tableau avec temps moyen)
Évolution temporelle (Courbe sur 7/30 jours)
🛠️ Dépendances Backend (Spring Boot)
pom.xml principales dépendances
<!-- Spring Boot Starter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
<!-- Spring Data MongoDB -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-mongodb</artifactId>
</dependency>
<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.11.5</version>
</dependency>
<!-- Validation -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
<!-- Lombok (optionnel) -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
</dependency>
🎨 Dépendances Frontend (Next.js)
package.json
{
  "dependencies": {
    "next": "^14.0.0",
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    "axios": "^1.6.0",
    "react-hook-form": "^7.48.0",
    "zod": "^3.22.0",
    "zustand": "^4.4.0",
    "recharts": "^2.10.0",
    "lucide-react": "^0.300.0",
    "date-fns": "^3.0.0"
  },
  "devDependencies": {
    "typescript": "^5.3.0",
    "tailwindcss": "^3.3.0",
    "@types/react": "^18.2.0",
    "@types/node": "^20.0.0",
    "eslint": "^8.55.0"
  }
}
🚀 Étapes de Développement
Phase 1-5 : Backend Core (J1-J2)
Focus sur les modèles, repositories, services et API REST de base pour utilisateurs, clients et plaintes.

Phase 6-9 : Backend Avancé (J3)
Système SLA, notifications, statistiques et sécurité JWT complète.

Phase 10-14 : Frontend Base (J4)
Configuration Next.js, authentification, layout et interfaces CRUD utilisateurs/clients.

Phase 15-18 : Frontend Avancé (J5)
Gestion complète des plaintes, workflow, dashboard avec graphiques et notifications.

Phase 19-20 : Tests & Déploiement (J6-J7)
Tests d'intégration, validation, documentation et mise en production.

🔗 Endpoints API (Backend)
Authentification
POST /api/auth/login - Connexion
POST /api/auth/logout - Déconnexion
GET /api/auth/me - Profil utilisateur
Utilisateurs
GET /api/users - Liste
POST /api/users - Créer
PUT /api/users/{id} - Modifier
DELETE /api/users/{id} - Supprimer
PATCH /api/users/{id}/toggle-status - Activer/Désactiver
Clients
GET /api/clients - Liste
POST /api/clients - Créer
PUT /api/clients/{id} - Modifier
DELETE /api/clients/{id} - Supprimer
GET /api/clients/{id}/complaints - Historique plaintes
Plaintes
GET /api/complaints - Liste (avec filtres)
POST /api/complaints - Créer
GET /api/complaints/{id} - Détail
PUT /api/complaints/{id} - Modifier
PATCH /api/complaints/{id}/status - Changer statut
PATCH /api/complaints/{id}/assign - Assigner agent
POST /api/complaints/{id}/comments - Ajouter commentaire
POST /api/complaints/{id}/attachments - Uploader fichier
Statistiques
GET /api/stats/overview - Vue d'ensemble
GET /api/stats/by-status - Par statut
GET /api/stats/by-category - Par catégorie
GET /api/stats/by-agent - Par agent
GET /api/stats/resolution-time - Temps moyen résolution
Notifications
GET /api/notifications - Liste notifications utilisateur
PATCH /api/notifications/{id}/read - Marquer comme lu
✅ Checklist de Démarrage Rapide
TIP

Commencez par ces étapes pour lancer votre développement

Créer la structure des dossiers backend et frontend
Initialiser Spring Boot avec Spring Initializr
Initialiser Next.js avec npx create-next-app@latest
Installer MongoDB localement ou utiliser MongoDB Atlas
Configurer les variables d'environnement (.env)
Créer les modèles MongoDB dans Spring Boot
Tester la connexion MongoDB
Implémenter JWT et tester l'authentification
Créer le premier endpoint (ex: liste utilisateurs)
Connecter le frontend au backend
📝 Variables d'Environnement
Backend .env / application.properties
# MongoDB
spring.data.mongodb.uri=mongodb://localhost:27017/complaintflow
spring.data.mongodb.database=complaintflow
# JWT
jwt.secret=votre_secret_key_tres_long_et_securise
jwt.expiration=86400000
# CORS
cors.allowed-origins=http://localhost:3000
# Server
server.port=8080
Frontend .env.local
NEXT_PUBLIC_API_URL=http://localhost:8080/api
🎓 Conseils de Développement
IMPORTANT

Développez de façon itérative : commencez par un module complet (ex: gestion utilisateurs) avant de passer au suivant

WARNING

Sécurité : Ne jamais stocker de mots de passe en clair. Utilisez toujours BCrypt

NOTE

Tests réguliers : Testez chaque endpoint avec Postman au fur et à mesure du développement

📚 Ressources Utiles
Documentation Spring Boot
Documentation Next.js
MongoDB Spring Data
JWT avec Spring Security
Next.js Authentication
🎯 Critères de Succès
✅ Utilisateurs peuvent se connecter selon leur rôle
✅ Plaintes sont créées et assignées correctement
✅ Système SLA calcule et alerte en temps réel
✅ Dashboard affiche des statistiques précises
✅ Interface responsive et intuitive
✅ Application déployée et accessible en ligne

Bon développement ! 🚀