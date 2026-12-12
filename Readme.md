# Examen Systèmes Distribués

Architecture micro-services (CQRS : *Write Side* / *Read Side*) sécurisée avec **Keycloak** (OAuth 2.0 / OpenID Connect), avec un frontend **Angular**.


---

## Customer-service

### Write Side

![Swagger - commandes customer](docs/images/image1.png)

**Ajouter un customer**

![](docs/images/image2.png)

**Modifier un customer**

![](docs/images/image3.png)

**Supprimer un customer**

![](docs/images/image4.png)

**Vérification des évènements dans MySQL**

![](docs/images/image5.png)

### Read Side

**Récupérer tous les customers**

![](docs/images/image6.png)

**Récupérer un customer par son id**

![](docs/images/image7.png)

---

## Inventory-service

### Write Side

![Swagger - commandes inventory](docs/images/image8.png)

**Ajouter une catégorie**

![](docs/images/image9.png)

**Modifier une catégorie**

![](docs/images/image10.png)

**Supprimer une catégorie**

![](docs/images/image11.png)

**Ajouter un produit**

![](docs/images/image12.png)

**Modifier un produit**

![](docs/images/image13.png)

**Supprimer un produit**

![](docs/images/image14.png)

**Vérification des évènements dans MySQL**

![](docs/images/image15.png)

### Read Side

**Récupérer toutes les catégories**

![](docs/images/image16.png)

**Récupérer une catégorie par son id**

![](docs/images/image17.png)

**Récupérer tous les produits**

![](docs/images/image18.png)

**Récupérer un produit par son id**

![](docs/images/image19.png)

---

## Discovery-service

![Eureka](docs/images/image20.png)

## Gateway-service

![Accès à inventory-service via la gateway](docs/images/image21.png)

---

## Order-service

### Write Side

![Swagger - commandes order](docs/images/image22.png)

**Ajouter une commande**

![](docs/images/image23.png)

### Read Side

![](docs/images/image24.png)

**Récupérer toutes les commandes**

> **OpenFeign** et **Circuit Breaker** sont utilisés pour récupérer les clients et les produits.

![](docs/images/image25.png)

---

## Config-service

![](docs/images/image26.png)

![](docs/images/image27.png)

---

## Angular

![Page orders](docs/images/image28.png)

---

## Keycloak / OAuth 2.0 / OpenID Connect

### 1. Démarrer Keycloak

![](docs/images/image29.png)

### 2. Créer un Realm

![](docs/images/image30.png)

![](docs/images/image31.png)

### 3. Créer un client

![](docs/images/image32.png)

### 4. Créer des utilisateurs

**USER1**

![](docs/images/image33.png)

**USER2**

![](docs/images/image34.png)

### 5. Créer des rôles

![](docs/images/image35.png)

![](docs/images/image36.png)

### 6. Affecter les rôles aux utilisateurs

**USER1**

![](docs/images/image37.png)

**USER2**

![](docs/images/image38.png)

---

## Sécurisation du backend (customer-service)

**Authentification par mot de passe**

![](docs/images/image39.png)

**Authentification par Refresh Token**

![](docs/images/image40.png)

**Récupération des clients** : route réservée au rôle `USER`.
Test avec l'access token d'un utilisateur `USER` :

![](docs/images/image41.png)

**Ajout d'un client** : route réservée au rôle `ADMIN`.

- Test avec l'access token d'un utilisateur `USER` (accès refusé) :

  ![](docs/images/image42.png)

- Test avec l'access token d'un utilisateur `ADMIN` (accès accepté) :

  ![](docs/images/image43.png)

---

## Sécurisation du frontend

![](docs/images/image44.png)
