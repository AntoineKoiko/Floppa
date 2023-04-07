# TP3

## Deploiement en continu

### Staging

[https://floppa-equipe-20-staging.fly.dev](https://floppa-equipe-20-staging.fly.dev)

### Production 

[https://floppa-equipe-20.fly.dev](https://floppa-equipe-20.fly.dev)

## Rétrospective TP2
## Pipeline CI

#### Combien de temps passiez-vous à vérifier et tester manuellement le code lors des intégrations et des remises avant l'implantation du pipeline de tests automatisés?

Cela devait nous prendre autour 2h-3h pour vérifier et tester le code.

#### Combien de temps passiez-vous à faire ces vérifications après l'implantation du CI?

Après l'implémentation du CI, cela devait nous prendre plus ou moins 30 min.

#### Quels sont les points positifs que le CI a apportés à votre processus? Donnez-en au moins 3.

1. Réduction du temps de développement grâce à l'automatisation des tests, ce qui entraine une diminution du temps accorder à la vérification et aux tests manuels du code existant.

2. La détection plus rapide d'erreurs/bogues dans le code ce qui permet de rapidement les corriger et d'éviter qu'ils ne deviennent plus importants.

3. Amélioration de la collaboration en permettant à tout le monde de travailler sur le même code et de fusionner fréquemment les modifications afin d'avoir toujours accès aux dernières modifications.

#### Le pipeline CI amène-t-il un élément qui pourrait devenir négatif ou dangereux pour le processus, le produit et/ou l'équipe? Justifiez.

Oui, si les tests automatisés sont mal conçus et qu'on se fie trop au pipeline CI sans faire de vérification manuelle, il peut y avoir des erreurs qui ne sont pas détectées.
Cela peut entrainer des bugs dans le produit final.

## Tests

#### Quelle proportion de temps passez-vous à faire l'implémentation du code fonctionnel versus celui des tests? Est-ce que cette proportion évolue au fil du temps? Pourquoi?

On passait environ 60% du temps à faire l'implémentation du code fonctionnel comparé à environ 40% du temps pour la création de tests. 
Cette proportion change dans le temps. En effet, elle peut diminuer plus le projet avance. 

Au début d'un projet, on passe plus de temps à l'écriture des tests pour s'assurer que le code fonctionne correctement. 
Toutefois, plus le projet avance et plus le code devient stable, on peut observer une diminution de la proportion de temps consacrée aux tests puisqu'une partie du code est déjà testée. 
Il est cependant nécessaire de continuer à créer des tests pour s'assurer de la qualité du code et pour identifier les bogues ou les comportements inattendus.

#### L'implémentation de tests augmentent naturellement la charge de travail. Comment cela a-t-il affecté votre processus? (ex : taille des issues/PRs, temps d'implémentation, planification, etc.)

En effet, l'implémentation des tests a entrainé des impacts sur le processus de développement. 
Le temps d'implémentation a augmenté puisque lors de l'ajout de nouvelles fonctionnalités ou de modifications au code, on doit aussi écrire des tests pour s'assurer qu'il n'y a pas de bogue ou de comportement inattendu.

L'ajout des tests a eu aussi un impact sur la planification du projet puisque l'on doit prévoir du temps non seulement pour les nouvelles fonctionnalités, mais aussi pour la réalisation des tests afin de pouvoir livrer à la date prévue.
Si les tests ne sont pas considérés dans la planification alors leurs ajouts peut entraîner des retards pour la livraison du projet.

Cependant, malgré l'augmentation de la charge de travail, l'implémentation de tests apportent plusieurs avantages importants tel qu'une amélioration de la qualité du code et une réduction des erreurs de programmation.

#### Avez-vous plus confiance en votre code maintenant que vous avez des tests? Justifiez.

Oui, l'ajout de test nous permet d'avoir une plus grande confiance en notre code. 
En effet, les tests permettent d'évaluer la qualité de notre logiciel en vérifiant que le code fonctionne correctement et que les requis implémentés répondent aux attentes. 
De plus, les tests nous aident à trouver des erreurs plus rapidement lors de l'ajout ou de la modification du code. 

C'est pourquoi, même si les tests ne permettent pas de garantir que notre logiciel est exempt de problèmes, il apporte toutefois une bonne vérification de la qualité du code et donc une plus grande confiance en notre programme.

#### Que pouvez-vous faire pour améliorer l'état actuel (début TP2) de vos tests? Donnez au moins trois solutions.

1. Corriger les tests liés aux services (ProductServiceTest, SellerServiceTest) puisqu'on ne vérifie présentement pas bien le comportement de notre code étant donné qu'on a aussi « mocker » les sorties. 
Comme on cherche à simuler le comportement des dépendances ou des entrées pour tester le code qui en dépend, il est plus pertinent de « mocker » seulement l'entrée.

2. Mieux lister les comportements attendus du code avant de rédiger les tests. 
En effet, en listant les attentes, on peut mieux identifier les fonctionnalités à tester et créer des tests plus significatifs.

3. Réduire la complexité de nos classes pour faciliter l'écriture des tests.
Des classes plus petites deviennent plus faciles à tester puisqu'il est plus simple d'isoler les fonctionnalités et on se retrouve aussi avec moins de cas à tester.

## Stories

###  #1- Description
En tant qu'acheteur, je peux créer mon compte.

#### Critères de succès
- Les acheteurs peuvent créer un compte en fournissant leur nom, prénom et courriel.

- Les informations fournies par l'acheteur sont validées avant d'être enregistrées dans la base de données.

- Si l'acheteur tente de créer un compte avec une adresse électronique déjà existante, un message d'erreur est retourné pour informer qu'un compte existe déjà avec cette adresse électronique.

- Un message de confirmation est affiché à l'acheteur une fois le que le compte a été créé avec succès.


###  #2- Description
En tant qu'acheteur, je peux laisser un commentaire sur un produit.

#### Critères de succès
- Les acheteurs peuvent laisser un commentaire sur les produits à l'aide d'une note et d'un commentaire

- Le commentaire et la note ne sont pas vides.

- Les acheteurs ne peuvent laisser qu'un seul commentaire/note par produit.

- Les commentaires sont enregistrés dans la base de données avec le produit correspondant et l'id de l'acheteur.

- Les commentaires laissés par l'acheteur sont affichés sur la page du produit correspondant.


###  #3- Description
En tant qu'acheteur, je peux laisser un commentaire sur un vendeur.

#### Critères de succès
- Les acheteurs peuvent laisser un commentaire sur les vendeurs à l'aide d'une note et d'un commentaire.

- Le commentaire et la note ne sont pas vides.

- Les acheteurs peuvent voir les commentaires laissés par d'autres acheteurs sur le profil du vendeur.

- Les commentaires ne peuvent pas être plus de 200 caractères.

- La note et le commentaire sont enregistrés dans la base de données avec le vendeur correspondant et l'id de l'acheteur.

###  #4- Description
En tant qu'acheteur, je peux obtenir l'historique de mes offres.

#### Critères de succès
- Les acheteurs peuvent accéder à leur historique d'offres.

- L'historique des offres inclut des informations telles que le nom du produit, le nom du vendeur, le prix offert, la date de l'offre et l'état de l'offre (selected/not selected).

- L'historique des offres inclut toutes les offres que l'acheteur a faites, y compris celles qui ont été sélectionnées et celle qui n'ont pas été sélectionnées.

## Planification du travail sur GitHub

### GitHub Project

<img width="1780" alt="Capture d’écran, le 2023-03-13 à 23 11 38" src="https://user-images.githubusercontent.com/98790014/227779057-773ba9a7-bd42-4212-9f7c-11320f598a40.png">

### Milestone

<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 13 19" src="https://user-images.githubusercontent.com/98790014/227779099-ae3da53f-d846-4a46-94f5-c597b7210ae0.png">

### Issues

<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 12 40" src="https://user-images.githubusercontent.com/98790014/227779153-a056834c-ce9a-4472-a9c4-351cd0881d9e.png">
<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 12 34" src="https://user-images.githubusercontent.com/98790014/227779165-e3d96be4-9cf6-4810-9ab7-91ac8e22445a.png">
<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 12 20" src="https://user-images.githubusercontent.com/98790014/227779177-f7cfa8d6-63b7-4e27-ab09-171edc1254ce.png">

### Pull request

<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 14 28" src="https://user-images.githubusercontent.com/98790014/227779133-ca770e35-7b14-4e17-9d1c-c85afd1a803b.png">

<img width="1260" alt="Capture d’écran, le 2023-03-13 à 23 15 02" src="https://user-images.githubusercontent.com/98790014/227779122-08c2f304-6517-4601-8ccd-a37c9b421c30.png">

<img width="1972" alt="Capture d’écran, le 2023-03-26 à 09 36 07" src="https://user-images.githubusercontent.com/98790014/227779475-35b185d7-84fc-440f-863f-14d497d454a3.png">
<img width="1472" alt="Capture d’écran, le 2023-03-26 à 09 36 28" src="https://user-images.githubusercontent.com/98790014/227779478-e4d73bed-cda1-474e-beec-2eadee5da600.png">

### Arbre de Commits

<img width="1638" alt="Capture d’écran, le 2023-03-26 à 09 38 16" src="https://user-images.githubusercontent.com/98790014/227779573-79c7ccdf-3fe0-489f-b60a-a652755c8f7e.png">

## Architecture

![Floppa-Architecture drawio](https://user-images.githubusercontent.com/98790014/230526482-b690e48b-1ca6-42cc-a14e-eabcb5542522.png)

### Trois points pour améliorer l'architecture

- Avant les modifications, les offres étaient un module différent et distinct des produits. Cela créait une complexité non nécessaire pour notre utilisation. 
Pour simplifier l'architecture, on a inclus les offres dans les produits. 

- Dans la version antérieure, une partie de la logique propre au produit était incluse dans la classe ProductService. 
Cela rendait la classe ProductService plus complexe et plus difficile à comprendre. 
Pour corriger le tout, la logique propre au produit a été déplacée dans la classe Product donc cela a permis de simplifier la classe ProductService. 

- Les mappers DTOs étaient complexes et prenaient trop d'arguments ce qui les rendait plus difficiles à utiliser. 
Afin de les simplifier, les mappers DTOs prennent maintenant uniquement un Product et un Seller.

