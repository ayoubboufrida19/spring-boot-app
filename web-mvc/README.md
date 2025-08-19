# Guide de Test des API REST avec Postman

## Description
Ce guide explique comment tester les API REST de l'application de facturation en utilisant Postman. L'application expose des endpoints REST pour gérer les clients, les factures et les lignes de facture.

## Configuration de Postman

### 1. Variables d'environnement
Créer une variable d'environnement dans Postman :
- **URL_BASE** : `http://localhost:8080`

## Endpoints API

### 📋 Gestion des Clients

#### **GET** - Lister tous les clients
```
GET {{URL_BASE}}/api/clients
```

#### **GET** - Obtenir un client par ID
```
GET {{URL_BASE}}/api/clients/{id}
```

#### **POST** - Créer un nouveau client
```
POST {{URL_BASE}}/api/clients
Content-Type: application/json

{
    "nom": "Dupont",
    "prenom": "Jean",
    "email": "jean.dupont@email.com",
    "telephone": "0123456789"
}
```

### 📄 Gestion des Factures

#### **GET** - Lister toutes les factures
```
GET {{URL_BASE}}/api/factures
```

#### **GET** - Obtenir une facture par ID
```
GET {{URL_BASE}}/api/factures/{id}
```

#### **POST** - Créer une nouvelle facture avec lignes
```
POST {{URL_BASE}}/factures/{idClient}
Content-Type: application/json

{
  "date": "2025-08-19",
  "lignes": [
    {
      "description": "Produit A",
      "prixUnitaireHt": 100.0,
      "quantite": 2,
      "tauxTva": 0.2
    },
    {
      "description": "Produit B",
      "prixUnitaireHt": 50.0,
      "quantite": 1,
      "tauxTva": 0.2
    }
  ]
}
```

#### **GET** - Obtenir toutes les factures d'un client
```
GET {{URL_BASE}}/factures/client/{idClient}
```

### 📊 Gestion des Lignes de Facture

#### **POST** - Ajouter une ligne à une facture existante
```
POST {{URL_BASE}}/api/lignes-facture
Content-Type: application/json

{
    "factureId": 1,
    "description": "Nouveau produit",
    "prixUnitaireHt": 75.0,
    "quantite": 3,
    "tauxTva": 0.2
}
```

#### **PUT** - Mettre à jour une ligne de facture
```
PUT {{URL_BASE}}/api/lignes-facture/{id}
Content-Type: application/json

{
    "description": "Produit modifié",
    "prixUnitaireHt": 85.0,
    "quantite": 2,
    "tauxTva": 0.2
}
```

#### **DELETE** - Supprimer une ligne de facture
```
DELETE {{URL_BASE}}/api/lignes-facture/{id}
```

## Tests de scénarios courants

### 1. Créer un client et une facture complète
```bash
# Étape 1: Créer un client
POST /api/clients
{
    "nom": "Martin",
    "prenom": "Sophie",
    "email": "sophie.martin@email.com",
    "telephone": "0123456789"
}

# Étape 2: Créer une facture avec lignes pour ce client
POST /factures/1
{
  "date": "2025-08-19",
  "lignes": [
    {
      "description": "Ordinateur portable",
      "prixUnitaireHt": 899.99,
      "quantite": 1,
      "tauxTva": 0.2
    },
    {
      "description": "Souris sans fil",
      "prixUnitaireHt": 29.99,
      "quantite": 2,
      "tauxTva": 0.2
    }
  ]
}

# Étape 3: Récupérer la facture créée
GET /api/factures/1
```

### 2. Récupérer toutes les factures d'un client spécifique
```bash
GET /factures/client/1
```

### 3. Obtenir une facture avec ses détails
```bash
GET /api/factures/1
```

## Codes de réponse HTTP

- **200 OK** : Requête réussie
- **201 Created** : Ressource créée avec succès
- **400 Bad Request** : Données invalides
- **404 Not Found** : Ressource non trouvée
- **500 Internal Server Error** : Erreur serveur

## Dépannage

### Erreur 400 Bad Request
- Vérifier le format JSON dans le body
- S'assurer que tous les champs requis sont présents
- Vérifier que le client existe avant de créer une facture

### Erreur 404 Not Found
- Vérifier l'URL et l'ID de la ressource
- S'assurer que la ressource existe

### Erreur 500 Internal Server Error
- Vérifier les logs de l'application
- S'assurer que la base de données est accessible

## Lancement de l'application

### 1. Démarrer l'application
```bash
# Dans le dossier web-mvc
./mvnw spring-boot:run
```

### 2. Vérifier que l'application tourne
```bash
curl http://localhost:8080/api/clients
```

## Configuration Postman rapide

### Headers par défaut
Créer une collection avec ces headers par défaut :
- `Content-Type: application/json`
- `Accept: application/json`

### Tests de base
Ajouter ces tests dans Postman pour vérifier les réponses :

```javascript
// Vérifier le statut 200
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

// Vérifier le Content-Type
pm.test("Content-Type is application/json", function () {
    pm.expect(pm.response.headers.get("Content-Type")).to.include("application/json");
});
