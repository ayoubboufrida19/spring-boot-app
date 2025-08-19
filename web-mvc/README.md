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
GET {{URL_BASE}}/clients
```

#### **GET** - Obtenir un client par ID
```
GET {{URL_BASE}}/clients/{id}
```

#### **POST** - Créer un nouveau client
```
POST {{URL_BASE}}/clients
Content-Type: application/json

{
    "nom": "Dupont",
    "email": "jean.dupont@email.com",
    
}
```

### 📄 Gestion des Factures

#### **GET** - Lister toutes les factures
```
GET {{URL_BASE}}/factures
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
POST {{URL_BASE}}/lignes-facture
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
PUT {{URL_BASE}}/lignes-facture/{id}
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
DELETE {{URL_BASE}}/lignes-facture/{id}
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



