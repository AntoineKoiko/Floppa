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

La couche **Api** est composée des classes :
- `Dto` : qui sont les objets permettants de transférer les données entre les couches
- `Ressource` : qui est responsable de l'interaction avec la partie HTTP
- `Assembler` : qui s'occupe de vérifier et transformer les objets de requêtes reçus par l'api en DTO interprétables par notre domaine

Les classes Ressources délèguent la validation et la transformation des objets de requêtes aux Assembleurs puis délèguent la logique d'affaire aux `Services`.

### La couche **Domain**

La couches `Api` intéragit avec la couche `Domain` via les `Services`. Les `Services` sont responsables de la logique d'affaire.

La couche `Domain` est composée des classes :
- `Entité` : qui sont les objets qui représentent les données de notre application: **Seller**, **Product**, **Offer**
- `Repository` : qui sont les objets qui permettent de faire des requêtes sur la base de données. Il s'agit ici d'interface, ce qui permettra de faciliter la transition avec **MongoDB**
- `Service` : qui sont responsables de la logique d'affaire
- `Factory` : qui sont responsables de la création des entitées et des attibuts qui leur sont propres: ID, date de création

## La couche **Infra**

La couche `Infra` est composée des classes implémentant les interfaces de **repository** du domaine.

## Les classes utilitaires

Dans le package **common** nous avons les classes utilitaires suivantes:
- `FieldValidation` : qui contient les méthodes de validations de champ de requête HTTP communes à plusieurs packages
- `Amount` : représente un prix
- `Email` : représente un email et est responsable de sa validation
- `PhoneNumber` : représente un numéro de téléphone et est responsable de sa validation


# Point d'amélioration de notre artchitecture

## Dépendances des services

Nos ProductService et SellerService ont des dépendances vers un repository d'un autre package, ce qui compromet le service comme seul point d'entrée d'un module du domaine. Cela reste un danger relatif, car il s'agit d'interaction entre des objets du domaine, mais cela peut remettre en question l'architecture logique.
Afin de contrer cela, nous pensons pouvoir créer des méthodes dans nos services retournant des objets plus riches et pertinents dans le but que les services n'aient plus besoin d'appeler directement les repositories des autres packages.

## Utilisation de DTO

Les DTOs sont utilisés pour les requêtes, les réponses et le passage entre les couches, cependant nous avons peut-être des problèmes de duplication de DTOs. De plus, nous nous sommes parfois limité à faire des assembler seulement dans la couche API ce qui a pour conséquence qu'on doit faire des transformations en DTO directement dans les services puisque ces derniers renvoient des DTOs. Afin d'améliorer ce point, nous pensons faire d'autre assembler dans la couche du domaine qui auront la responsabilité de transformer les objets dans cette couche. Cela nous permettra aussi de faciliter la réalisation de tests.
