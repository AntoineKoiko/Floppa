# Architecture du projet

## Packages

Le Projet est divisé en 5 packages principaux:
- **app** : contient le code pour les ressources portant sur l'applicaiton (`GET /health`)
- **product** : contient le code pour les ressources portant sur les produits
- **offer** : contient le code pour les ressources portant sur les offres 
- **seller** : contient le code pour les ressources portant sur les vendeurs 
- **common** : contient le code commun à tous les autres packages

## Diagramme de classes

![Diagramme de classes](./images/diagramme_classes.png)

Nos 4 packages principaux (excluant **common**) sont divisés en couches.

### La couche **Api**

La couches **Api** est composée des classes :
- `Dto` : qui sont les objets permettants de transférer les données entre les couches
- `Ressource` : qui est responsable de l'interaction avec la partie HTTP
- `Assembler` : qui s'occupe de verifier et transformer les bojets de requêtes recus par l'api en DTO interprétables par notre domaines

Las classes `Ressources` déléguent la validation et la transformation des objets de requêtes aux `Assembleurs` puis déléguent
la logique d'affaire aux `Services`.

### La couche **Domain**

La couches `Api` intéragit avec la couche `Domain` via les `Services`. Les `Services` sont responsables de la logique d'affaire.

La couche `Domain` est composée des classes :
- `Entité` : qui sont les objets qui représentent les données de notre application: **Seller**, **Product**, **Offer**
- `Repository` : qui sont les objets qui permettent de faire des requêtes sur la base de données. Il s'agit ici d'interface, ce qui permettra de faciliter la transition avec **MongoDB**
- `Service` : qui sont responsable de la logique d'affaire
- `Factory` : qui sont responsable de la création des entitées et des attibuts qui leurs sont propres: **ID**, **date de création**

## La couche **Infra**

La couche `Infra` est composée des classes implémentant les interfaces de **repository** du domaine.

## Les classes utilitaires

Dans le package **common** nous avons les classes utilitaires suivantes:
- `FieldVAlidation` : qui contient les méthodes de validations de champp de requête HTTP communes a plusieurs packages
- `Amount` : représentent un prix
- `Email` : représentent un email et est responsable de sa validation
- `PhoneNumber` : représentent un numéro de téléphone et est responsable de sa validation

# Point d'amélioration de notre artchitecture

## Dépendances des services

Nos `ProductService` et `SellerService` on des dépendances vers un repository d'un autre packages, ce qui compromet le **service**
comme seul point d'entrée d'un module du domaines. Cela reste un danger relatif car il s'agit d'interaction entre objet du domaines mais cela peut remettre en question l'architecutre logique.
Afin de contrer cela nous pensons pouvoir faire des méthodes dans nos services retrounant des objet plus riches et pertinents afin que les services n'est plus besoins d'appelé directements des repositories d'autres packages.

## Utilisation de DTO

Nous utilisons bien des DTO, pours les requêtes, les réponses et le passage entre les couchees, cependant nous avons peut etre des problemes
de duplication de DTO. De plus nous nous sommes parfois limité a faires des assembler dans la couche API, cependant les services renvoient des DTO, ce qui nous a amené
a faire des transformations en DTO directement dans des services.
Afin d'améliorer ce point nous pensons fairees d'autre assembler dans la couches du domaines qui auront la responsabilité de transofrmer les objets dans cette couches.
Cela nous permettra aussi de faciliter la réalisation de tests.


